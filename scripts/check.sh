#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
command -v mvn >/dev/null || { echo 'Помилка: Maven (mvn) не знайдено.' >&2; exit 1; }
mvn clean verify
printf '\n--- Контрольні приклади ---\n'
java -jar target/pr5-kyian-1.0-SNAPSHOT.jar "abcTESTabc" "abcTES" "TTEST" "TETEST" "test" ""
printf '\n--- Трасування виправлення ---\n'
java -jar target/pr5-kyian-1.0-SNAPSHOT.jar --trace "TTEST"
