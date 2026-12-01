package homework.h01;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsTrueWhenNoTrailingZeros() {
        assertEquals(true, solution.isSameAfterReversals(526));
    }

    @Test
    void returnsFalseWhenHasTrailingZeros() {
        assertEquals(false, solution.isSameAfterReversals(1800));
    }

    @Test
    void returnsTrueForZero() {
        assertEquals(true, solution.isSameAfterReversals(0));
    }
}