package homework.h01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsTwoForThirtyEight() {
        assertEquals(2, solution.addDigits(38));
    }

    @Test
    void returnsZeroForZero() {
        assertEquals(0, solution.addDigits(0));
    }

    @Test
    void returnsNineForMultipleOfNine() {
        assertEquals(9, solution.addDigits(18));
    }
}