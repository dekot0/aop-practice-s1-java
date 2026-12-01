package homework.h00;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsDoubleForOddNumber() {
        assertEquals(10, solution.smallestEvenMultiple(5));
    }

    @Test
    void returnsSameNumberForEvenNumber() {
        assertEquals(6, solution.smallestEvenMultiple(6));
    }

    @Test
    void returnsTwoForMinimumValue() {
        assertEquals(2, solution.smallestEvenMultiple(1));
    }

    @Test
    void returnsDoubleForMaximumOddValue() {
        assertEquals(298, solution.smallestEvenMultiple(149));
    }
}