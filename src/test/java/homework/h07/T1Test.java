package homework.h07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsThreeForFirstExample() {
        assertEquals(3, solution.findMaxConsecutiveOnes(new int[] {1, 1, 0, 1, 1, 1}));
    }

    @Test
    void returnsTwoForSecondExample() {
        assertEquals(2, solution.findMaxConsecutiveOnes(new int[] {1, 0, 1, 1, 0, 1}));
    }

    @Test
    void returnsZeroForSingleZero() {
        assertEquals(0, solution.findMaxConsecutiveOnes(new int[] {0}));
    }

    @Test
    void returnsOneForSingleOne() {
        assertEquals(1, solution.findMaxConsecutiveOnes(new int[] {1}));
    }

    @Test
    void returnsLengthWhenAllAreOnes() {
        assertEquals(4, solution.findMaxConsecutiveOnes(new int[] {1, 1, 1, 1}));
    }

    @Test
    void returnsZeroWhenAllAreZeros() {
        assertEquals(0, solution.findMaxConsecutiveOnes(new int[] {0, 0, 0}));
    }
}
