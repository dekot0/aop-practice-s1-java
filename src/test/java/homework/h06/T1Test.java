package homework.h06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsFizzOnThird() {
        assertEquals(List.of("1", "2", "Fizz"), solution.fizzBuzz(3));
    }

    @Test
    void returnsBuzzOnFifth() {
        assertEquals(List.of("1", "2", "Fizz", "4", "Buzz"), solution.fizzBuzz(5));
    }

    @Test
    void returnsFullListForFifteen() {
        assertEquals(
                List.of(
                        "1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13",
                        "14", "FizzBuzz"),
                solution.fizzBuzz(15));
    }

    @Test
    void returnsOnlyNumberOneForMinimumInput() {
        assertEquals(List.of("1"), solution.fizzBuzz(1));
    }

    @Test
    void returnsCorrectSizeForMaximumInput() {
        assertEquals(10_000, solution.fizzBuzz(10_000).size());
    }
}
