#!/usr/bin/env python3
"""Compile isolated lecture examples and record actual process output (Python 3.9+)."""
from pathlib import Path
import subprocess, json, shlex, time, sys, datetime, tempfile, atexit
ROOT = Path(__file__).resolve().parents[1]
ENTRIES = json.loads((ROOT / 'scripts/manifest.json').read_text())
BUILD = tempfile.TemporaryDirectory(prefix='lecture13-build-')
atexit.register(BUILD.cleanup)
BUILD_ROOT = Path(BUILD.name)

def execute(args, cwd=ROOT):
    start = time.perf_counter()
    try:
        p = subprocess.run(args, cwd=cwd, text=True, capture_output=True, timeout=90)
        result = dict(command=shlex.join(args), cwd=str(cwd), exit_code=p.returncode, stdout=p.stdout, stderr=p.stderr)
    except FileNotFoundError as e:
        result = dict(command=shlex.join(args), cwd=str(cwd), exit_code=127, stdout='', stderr=str(e))
    except subprocess.TimeoutExpired as e:
        result = dict(command=shlex.join(args), cwd=str(cwd), exit_code=124, stdout=str(e.stdout or ''), stderr=str(e.stderr or '')+'\nTimeout: 90 seconds')
    result['seconds'] = round(time.perf_counter() - start, 6)
    return result

def one(entry):
    key = Path(entry['listing']).stem
    out = BUILD_ROOT / key
    out.mkdir(parents=True, exist_ok=True)
    compile_result = execute(['javac', '-encoding', 'UTF-8', '-d', str(out)] + [str(ROOT / p) for p in entry['sources']])
    results = [compile_result]
    if compile_result['exit_code'] == 0:
        results.append(execute(['java', '-cp', str(out), entry['main']], out))
        if entry['slide'] == 24:
            for arg in ('graduated', 'unknown'):
                results.append(execute(['java', '-cp', str(out), entry['main'], arg], out))
        if entry['slide'] == 16:
            results.append(execute(['java', '-cp', str(out), entry['main'], 'Kyian'], out))
        classes = sorted(p.stem for p in out.glob('*.class'))
        bytecode = execute(['javap', '-classpath', str(out), '-c', '-p', '-v'] + classes)
        results.append(bytecode)
        (ROOT / 'logs' / (key + '.javap.txt')).write_text(bytecode['stdout'] + bytecode['stderr'])
    return results

def section(r):
    return f"Команда: `{r['command']}`\n\nCWD: `{r['cwd']}`; exit code: **{r['exit_code']}**; час: {r['seconds']} s.\n\nstdout:\n```text\n{r['stdout'] or '(empty)'}\n```\n\nstderr:\n```text\n{r['stderr'] or '(empty)'}\n```\n"

# One-example mode prints commands and real output, for manual Terminal screenshots.
if len(sys.argv) > 1:
    selected = [e for e in ENTRIES if str(e['slide']) == str(int(sys.argv[1])) and 'main' in e and 'status' not in e]
    (ROOT / 'logs').mkdir(exist_ok=True)
    exit_codes = []
    for e in selected:
        for r in one(e):
            exit_codes.append(r['exit_code'])
            print('$ ' + r['command'], flush=True)
            if r['command'].startswith('javap'):
                print('\n'.join(line for line in r['stdout'].splitlines() if any(x in line for x in ('invokevirtual', 'invokespecial', 'invokeinterface', 'invokedynamic', 'NestHost:', 'NestMembers:'))))
                print('(Full javap output saved in logs/)')
            else:
                print(r['stdout'], end=''); print(r['stderr'], end='', file=sys.stderr)
            print(f"exit={r['exit_code']}; elapsed={r['seconds']}s", flush=True)
    sys.exit(0 if selected and all(code == 0 for code in exit_codes) else 1)

(ROOT / 'logs').mkdir(exist_ok=True)
environment = [execute(cmd) for cmd in [['java','-version'], ['javac','-version'], ['mvn','-version'], ['/usr/libexec/java_home','-V'], ['zsh','-c','command -v jextract'], ['zsh','-c','for p in /path/to/include/spng.h /opt/homebrew/include/spng.h /usr/local/include/spng.h /opt/homebrew/lib/libspng.dylib /usr/local/lib/libspng.dylib; do if test -f "$p"; then echo "FOUND $p"; else echo "MISSING $p"; fi; done']]]
report=['# Фактичне виконання — лекція 13\n', 'UTC: '+datetime.datetime.now(datetime.timezone.utc).isoformat()+'\n', '## Стан завершення\n\nСкріншоти не створено: Computer Use заборонив доступ до com.apple.Terminal з міркувань безпеки. Критерій повного завершення завдання НЕ виконаний. Нижче — справжні результати процесів, а не скріншоти.\n', '## Середовище\n']
report += [section(r) for r in environment]
rows=[]; all_results=[]
for e in ENTRIES:
    key=Path(e['listing']).stem
    report.append(f"## Слайд {e['slide']}: {e['title']}\n")
    if 'status' in e:
        results=[]
        # Record actual missing-command / compilation diagnostics, without fabricating bindings.
        if e['listing'].endswith('.sh'):
            results=[execute(['bash', str(ROOT/e['listing'])])]
        else:
            out=BUILD_ROOT/key;out.mkdir(parents=True,exist_ok=True)
            results=[execute(['javac','-encoding','UTF-8','-d',str(out)]+[str(ROOT/p) for p in e['sources']])]
        status=e['status']
    else:
        results=one(e)
        status='PASS' if all(r['exit_code']==0 and not r['stderr'] for r in results) else 'FAIL (див. stdout/stderr)'
    print(f"{key}: {status}",flush=True)
    (ROOT/'logs'/(key+'.json')).write_text(json.dumps(results,ensure_ascii=False,indent=2)+'\n')
    all_results.append(dict(key=key,status=status,results=results))
    report.append(f"**{status}**. {e['note']}\n\nОригінал: `{e['listing']}`.\n")
    for r in results:
        if r['command'].startswith('javap'):
            relevant='\n'.join(line for line in r['stdout'].splitlines() if any(x in line for x in ('invokevirtual','invokespecial','invokeinterface','invokedynamic','NestHost:','NestMembers:')))
            report.append(f"Команда: `{r['command']}`\n\nexit code: {r['exit_code']}; stderr: `{r['stderr'] or '(empty)'}`. Повний stdout: [javap](logs/{key}.javap.txt). Витяг:\n```text\n{relevant}\n```\n")
        else: report.append(section(r))
    result='blocked: missing external dependency' if 'status' in e else ' / '.join(r['stdout'].strip().replace('\n','; ')[:180] or '(без stdout)' for r in results if r['command'].startswith('java '))
    rows.append(f"| {e['slide']} | {e['title']} | [{Path(e['listing']).name}]({e['listing']}) | {e['kind']} | `python3 scripts/run_examples.py {e['slide']}` | відсутній: доступ до Terminal заблоковано | {status}: {result.replace('|','/')} |")
passed=sum(e['status']=='PASS' for e in all_results)
summary=f"32 оригінальні кодові блоки з PPTX (31 Java та 1 команда jextract). Успішно виконано {passed} демонстрацій; 2 блоки слайда 26 заблоковано зовнішніми залежностями. Скріншотів: 0; потрібно 30."
report.insert(2,summary+'\n')
(ROOT/'EXECUTION_REPORT.md').write_text('\n'.join(report))
print(summary)
