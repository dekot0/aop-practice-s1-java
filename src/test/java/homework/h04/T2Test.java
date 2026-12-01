package homework.h04;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void squaresFirstExample() {
        assertArrayEquals(
                new int[] {0, 1, 9, 16, 100}, solution.sortedSquares(new int[] {-4, -1, 0, 3, 10}));
    }

    @Test
    void squaresSecondExample() {
        assertArrayEquals(
                new int[] {4, 9, 9, 49, 121}, solution.sortedSquares(new int[] {-7, -3, 2, 3, 11}));
    }

    @Test
    void squaresSingleNegativeElement() {
        assertArrayEquals(new int[] {25}, solution.sortedSquares(new int[] {-5}));
    }

    @Test
    void squaresAllNegativeNumbers() {
        assertArrayEquals(
                new int[] {1, 4, 9}, solution.sortedSquares(new int[] {-3, -2, -1}));
    }

    @Test
    void squaresAllPositiveNumbers() {
        assertArrayEquals(new int[] {1, 4, 9}, solution.sortedSquares(new int[] {1, 2, 3}));
    }

    @Test
    void handlesMaximumAbsoluteValue() {
        assertArrayEquals(
                new int[] {100_000_000, 100_000_000},
                solution.sortedSquares(new int[] {-10_000, 10_000}));
    }
}