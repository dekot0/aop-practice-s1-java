package homework.h02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsAverageForFirstExample() {
        assertEquals(2500.0, solution.average(new int[] {4000, 3000, 1000, 2000}), 1e-5);
    }

    @Test
    void returnsMiddleValueForThreeElements() {
        assertEquals(2000.0, solution.average(new int[] {1000, 2000, 3000}), 1e-5);
    }

    @Test
    void returnsFractionalAverage() {
        assertEquals(2000.5, solution.average(new int[] {1000, 2000, 2001, 5000}), 1e-5);
    }
}