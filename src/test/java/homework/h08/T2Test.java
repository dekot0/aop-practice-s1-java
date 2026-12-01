package homework.h08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsResultForFirstExample() {
        assertEquals(
                List.of(true, true, true, false, true),
                solution.kidsWithCandies(new int[] {2, 3, 5, 1, 3}, 3));
    }

    @Test
    void returnsResultForSecondExample() {
        assertEquals(
                List.of(true, false, false, false, false),
                solution.kidsWithCandies(new int[] {4, 2, 1, 1, 2}, 1));
    }

    @Test
    void returnsResultForThirdExample() {
        assertEquals(
                List.of(true, false, true), solution.kidsWithCandies(new int[] {12, 1, 12}, 10));
    }

    @Test
    void returnsTrueWhenKidsAlreadyHaveEqualCandies() {
        assertEquals(List.of(true, true), solution.kidsWithCandies(new int[] {5, 5}, 1));
    }

    @Test
    void returnsTrueWhenExtraCandiesExactlyReachMaximum() {
        assertEquals(List.of(true, true), solution.kidsWithCandies(new int[] {3, 5}, 2));
    }

    @Test
    void handlesMaximumValues() {
        assertEquals(List.of(true, true), solution.kidsWithCandies(new int[] {1, 100}, 99));
    }
}
