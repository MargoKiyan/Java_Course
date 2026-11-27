package ua.kyian.pr5;

final class OriginalDiagramAutomaton {
    private OriginalDiagramAutomaton() {
    }

    static State recognize(String input) {
        State current = State.S;
        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);
            current = switch (current) {
                case S -> symbol == 'T' ? State.ONE : State.S;
                case ONE -> symbol == 'E' ? State.TWO : State.S;
                case TWO -> symbol == 'S' ? State.THREE : State.S;
                case THREE -> symbol == 'T' ? State.F : State.S;
                case F -> State.F;
            };
        }
        return current;
    }
}
