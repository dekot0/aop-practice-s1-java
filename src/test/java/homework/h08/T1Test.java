package homework.h08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsFourForFirstExample() {
        assertEquals(4, solution.numIdenticalPairs(new int[] {1, 2, 3, 1, 1, 3}));
    }

    @Test
    void returnsSixForSecondExample() {
        assertEquals(6, solution.numIdenticalPairs(new int[] {1, 1, 1, 1}));
    }

    @Test
    void returnsZeroForThirdExample() {
        assertEquals(0, solution.numIdenticalPairs(new int[] {1, 2, 3}));
    }

    @Test
    void returnsZeroForSingleElement() {
        assertEquals(0, solution.numIdenticalPairs(new int[] {1}));
    }

    @Test
    void returnsOneForTwoEqualElements() {
        assertEquals(1, solution.numIdenticalPairs(new int[] {100, 100}));
    }
}