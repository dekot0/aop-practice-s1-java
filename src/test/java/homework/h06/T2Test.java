package homework.h06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsSixForFourteen() {
        assertEquals(6, solution.numberOfSteps(14));
    }

    @Test
    void returnsFourForEight() {
        assertEquals(4, solution.numberOfSteps(8));
    }

    @Test
    void returnsTwelveForOneHundredTwentyThree() {
        assertEquals(12, solution.numberOfSteps(123));
    }

    @Test
    void returnsZeroForZero() {
        assertEquals(0, solution.numberOfSteps(0));
    }

    @Test
    void returnsOneForOne() {
        assertEquals(1, solution.numberOfSteps(1));
    }

    @Test
    void handlesMaximumValue() {
        assertEquals(62, solution.numberOfSteps(1_000_000_000));
    }
}