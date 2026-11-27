package ua.kyian.pr5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) throws IOException {
        boolean trace = args.length > 0 && "--trace".equals(args[0]);
        int startIndex = trace ? 1 : 0;

        if (startIndex < args.length) {
            for (int i = startIndex; i < args.length; i++) {
                evaluate(args[i], trace);
            }
            return;
        }

        System.out.println("Автомат пошуку TEST. Введіть рядок (Ctrl+D для виходу):");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                evaluate(line, trace);
            }
        }
    }

    private static void evaluate(String input, boolean trace) {
        State state = State.S;
        if (trace) {
            System.out.println("Трасування: \"" + printable(input) + "\"");
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                State next = TestAutomaton.step(state, c);
                System.out.printf("  [%d] '%s': %s -> %s%n", i, printable(String.valueOf(c)), state, next);
                state = next;
            }
        } else {
            state = TestAutomaton.recognize(input);
        }
        System.out.printf("\"%s\" -> %s%n", printable(input), state);
    }

    private static String printable(String input) {
        return input.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r");
    }
}
