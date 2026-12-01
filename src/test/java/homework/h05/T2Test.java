package homework.h05;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class T2Test {
    private final T2 solution = new T2();

    @Test
    void returnsTrueForFirstExample() {
        assertEquals(true, solution.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void returnsFalseForSecondExample() {
        assertEquals(false, solution.isPalindrome("race a car"));
    }

    @Test
    void returnsTrueForOnlySpaces() {
        assertEquals(true, solution.isPalindrome(" "));
    }

    @Test
    void returnsTrueForSingleLetter() {
        assertEquals(true, solution.isPalindrome("a"));
    }

    @Test
    void returnsFalseWhenDigitAndLetterDiffer() {
        assertEquals(false, solution.isPalindrome("0P"));
    }

    @Test
    void returnsTrueWhenSkippingNonAlphanumericOnBothSides() {
        assertEquals(true, solution.isPalindrome(".,a b,a.,"));
    }

    @Test
    void ignoresLetterCase() {
        assertEquals(true, solution.isPalindrome("Aa"));
    }
}