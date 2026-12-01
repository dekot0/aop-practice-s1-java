package homework.h00;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void countsOddsForFirstExample() {
        assertEquals(3, solution.countOdds(3, 7));
    }

    @Test
    void countsOddsForSecondExample() {
        assertEquals(1, solution.countOdds(8, 10));
    }

    @Test
    void returnsZeroForSingleEvenNumber() {
        assertEquals(0, solution.countOdds(2, 2));
    }

    @Test
    void returnsOneForSingleOddNumber() {
        assertEquals(1, solution.countOdds(1, 1));
    }
}