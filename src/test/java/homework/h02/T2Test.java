package homework.h02;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsNineteenForFirstExample() {
        assertEquals(19, solution.differenceOfSums(10, 3));
    }

    @Test
    void returnsFifteenForSecondExample() {
        assertEquals(15, solution.differenceOfSums(5, 6));
    }

    @Test
    void returnsNegativeFifteenWhenEverythingIsDivisible() {
        assertEquals(-15, solution.differenceOfSums(5, 1));
    }
}