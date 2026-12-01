package homework.h03;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsTwoForFive() {
        assertEquals(2, solution.findComplement(5));
    }

    @Test
    void returnsZeroForOne() {
        assertEquals(0, solution.findComplement(1));
    }

    @Test
    void returnsOneForTwo() {
        assertEquals(1, solution.findComplement(2));
    }

    @Test
    void returnsZeroForMaximumValue() {
        assertEquals(0, solution.findComplement(Integer.MAX_VALUE));
    }
}