package ua.kyian.pr5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TestAutomatonExhaustiveTest {
    @Test
    void exhaustiveInputsOverTestAlphabetUpToEightCharacters() {
        char[] alphabet = {'T', 'E', 'S', 'X'};
        long checked = 0;
        for (int length = 0; length <= 8; length++) {
            long combinations = 1L << (2 * length);
            for (long value = 0; value < combinations; value++) {
                long digits = value;
                char[] chars = new char[length];
                for (int i = 0; i < length; i++) {
                    chars[i] = alphabet[(int) (digits & 3)];
                    digits >>>= 2;
                }
                String input = new String(chars);
                assertEquals(oracle(input), TestAutomaton.recognize(input),
                        () -> "Помилка для: " + input);
                checked++;
            }
        }
        assertEquals(87_381, checked);
    }

    @Test
    void independentResultForPrefixesAndSuffixes() {
        List<String> inputs = new ArrayList<>();
        for (String left : List.of("", "T", "TE", "TES", "TT", "TET")) {
            for (String right : List.of("", "T", "TE", "TES", "TEST", "XTEST")) {
                inputs.add(left + right);
            }
        }
        inputs.forEach(input -> assertEquals(oracle(input), TestAutomaton.recognize(input)));
    }

    static State oracle(String input) {
        if (input.contains("TEST")) return State.F;
        if (input.endsWith("TES")) return State.THREE;
        if (input.endsWith("TE")) return State.TWO;
        if (input.endsWith("T")) return State.ONE;
        return State.S;
    }
}
