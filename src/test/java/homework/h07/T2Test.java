package homework.h07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsThreeForFirstExample() {
        assertEquals(3, solution.countPairs(List.of(-1, 1, 2, 3, 1), 2));
    }

    @Test
    void returnsTenForSecondExample() {
        assertEquals(10, solution.countPairs(List.of(-6, 2, 5, -2, -7, -1, 3), -2));
    }

    @Test
    void returnsZeroForSingleElement() {
        assertEquals(0, solution.countPairs(List.of(1), 2));
    }