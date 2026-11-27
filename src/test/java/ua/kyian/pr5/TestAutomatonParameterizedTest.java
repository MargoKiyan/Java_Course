package ua.kyian.pr5;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class TestAutomatonParameterizedTest {
    @ParameterizedTest(name = "{index}: {0} -> {1}")
    @MethodSource("functionalCases")
    void returnsCorrectFinalState(String input, State expected) {
        assertEquals(expected, TestAutomaton.recognize(input));
    }

    static Stream<Arguments> functionalCases() {
        return Stream.of(
                Arguments.of("", State.S),
                Arguments.of("abc", State.S),
                Arguments.of("T", State.ONE),
                Arguments.of("TE", State.TWO),
                Arguments.of("TES", State.THREE),
                Arguments.of("TEST", State.F),
                Arguments.of("abcTES", State.THREE),
                Arguments.of("abcTESTabc", State.F),
                Arguments.of("TESTabc", State.F),
                Arguments.of("abcTEST", State.F),
                Arguments.of("TESTTEST", State.F),
                Arguments.of("XXTESTXXTEST", State.F),
                Arguments.of("TTEST", State.F),
                Arguments.of("TETEST", State.F),
                Arguments.of("TTTEST", State.F),
                Arguments.of("TETTEST", State.F),
                Arguments.of("TT", State.ONE),
                Arguments.of("TET", State.ONE),
                Arguments.of("TETE", State.TWO),
                Arguments.of("TETES", State.THREE),
                Arguments.of("TESX", State.S),
                Arguments.of("TEET", State.ONE),
                Arguments.of("TESE", State.S),
                Arguments.of("T E S T", State.ONE),
                Arguments.of("test", State.S),
                Arguments.of("Test", State.S),
                Arguments.of("TesT", State.ONE),
                Arguments.of("ТEST", State.ONE),
                Arguments.of("Привіт TEST світ", State.F),
                Arguments.of("TES😀TEST", State.F),
                Arguments.of("TEST😀TES", State.F),
                Arguments.of("\nTEST\t", State.F),
                Arguments.of("TE" + '\0' + "ST", State.ONE));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "aTTEST", "abcTETESTxyz"})
    void starredCounterexamplesFixOriginalGraph(String input) {
        assertNotEquals(State.F, OriginalDiagramAutomaton.recognize(input),
                "Для цього прикладу вихідна схема повинна помилятися");
        assertEquals(State.F, TestAutomaton.recognize(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TEST", "TESTa", "TESTTEST", "aTESTa", "TESTTTEST"})
    void remainsFinalAfterMatch(String input) {
        assertEquals(State.F, TestAutomaton.recognize(input));
    }

    @Test
    void nullInputRejectedExplicitly() {
        assertThrows(NullPointerException.class, () -> TestAutomaton.recognize(null));
    }

    @Test
    void veryLongInputIsHandled() {
        String input = "x".repeat(200_000) + "TETEST" + "z".repeat(200_000);
        assertEquals(State.F, TestAutomaton.recognize(input));
    }

    @ParameterizedTest(name = "{index}: {0} + {1} = {2}")
    @MethodSource("transitions")
    void hasCorrectTransitionTable(State source, char letter, State expected) {
        assertEquals(expected, TestAutomaton.step(source, letter));
    }

    static Stream<Arguments> transitions() {

        return Stream.of(
                Arguments.of(State.S, 'T', State.ONE),
                Arguments.of(State.S, 'E', State.S),
                Arguments.of(State.S, 'S', State.S),
                Arguments.of(State.S, 'X', State.S),
                Arguments.of(State.ONE, 'T', State.ONE),
                Arguments.of(State.ONE, 'E', State.TWO),
                Arguments.of(State.ONE, 'S', State.S),
                Arguments.of(State.ONE, 'X', State.S),
                Arguments.of(State.TWO, 'T', State.ONE),
                Arguments.of(State.TWO, 'E', State.S),
                Arguments.of(State.TWO, 'S', State.THREE),
                Arguments.of(State.TWO, 'X', State.S),
                Arguments.of(State.THREE, 'T', State.F),
                Arguments.of(State.THREE, 'E', State.S),
                Arguments.of(State.THREE, 'S', State.S),
                Arguments.of(State.THREE, 'X', State.S),
                Arguments.of(State.F, 'T', State.F),
                Arguments.of(State.F, 'E', State.F),
                Arguments.of(State.F, 'S', State.F),
                Arguments.of(State.F, 'X', State.F));
    }

    @Test
    void nullStateRejectedExplicitly() {
        assertThrows(NullPointerException.class, () -> TestAutomaton.step(null, 'T'));
    }
}
