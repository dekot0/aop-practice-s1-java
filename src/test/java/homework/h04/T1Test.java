package homework.h04;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsThirtyFourForFirstExample() {
        assertEquals(34, solution.maxProductDifference(new int[] {5, 6, 2, 7, 4}));
    }

    @Test
    void returnsSixtyFourForSecondExample() {
        assertEquals(64, solution.maxProductDifference(new int[] {4, 2, 5, 9, 7, 4, 8}));
    }

    @Test
    void returnsZeroWhenAllNumbersAreEqual() {
        assertEquals(0, solution.maxProductDifference(new int[] {1, 1, 1, 1}));
    }

    @Test
    void worksForMinimumLength() {
        assertEquals(10, solution.maxProductDifference(new int[] {1, 2, 3, 4}));
    }

    @Test
    void worksForMaximumValues() {
        assertEquals(
                99_999_999, solution.maxProductDifference(new int[] {10_000, 10_000, 1, 1}));
    }
}