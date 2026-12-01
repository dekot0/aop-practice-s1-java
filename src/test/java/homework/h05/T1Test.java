package homework.h05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T1Test {
    private final T1 solution = new T1();

    @Test
    void returnsTrueForFirstExample() {
        assertEquals(true, solution.isAnagram("anagram", "nagaram"));
    }

    @Test
    void returnsFalseForSecondExample() {
        assertEquals(false, solution.isAnagram("rat", "car"));
    }

    @Test
    void returnsFalseForDifferentLengths() {
        assertEquals(false, solution.isAnagram("a", "ab"));
    }

    @Test
    void returnsTrueForSingleLetter() {
        assertEquals(true, solution.isAnagram("a", "a"));
    }

    @Test
    void returnsFalseForSingleDifferentLetters() {
        assertEquals(false, solution.isAnagram("a", "b"));
    }

    @Test
    void returnsFalseWhenLetterCountsDiffer() {
        assertEquals(false, solution.isAnagram("aab", "abb"));
    }
}
