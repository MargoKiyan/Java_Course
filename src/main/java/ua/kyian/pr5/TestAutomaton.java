package ua.kyian.pr5;

import java.util.Objects;

public final class TestAutomaton {
    private TestAutomaton() {
    }

    public static State step(State current, char symbol) {
        Objects.requireNonNull(current, "current");
        return switch (current) {
            case S -> symbol == 'T' ? State.ONE : State.S;
            case ONE -> {
                if (symbol == 'E') yield State.TWO;

                yield symbol == 'T' ? State.ONE : State.S;
            }
            case TWO -> {
                if (symbol == 'S') yield State.THREE;

                yield symbol == 'T' ? State.ONE : State.S;
            }
            case THREE -> symbol == 'T' ? State.F : State.S;
            case F -> State.F;
        };
    }

    public static State recognize(String input) {
        Objects.requireNonNull(input, "input");
        State current = State.S;
        for (int i = 0; i < input.length(); i++) {
            current = step(current, input.charAt(i));
        }
        return current;
    }
}
