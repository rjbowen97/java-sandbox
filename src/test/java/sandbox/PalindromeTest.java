package sandbox;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Palindrome")
class PalindromeTest {

    @Test
    @DisplayName("isPalindrome returns true for single-word palindromes")
    void isPalindrome_shouldReturnTrue_forSingleWordPalindromes() {
        assertTrue(Palindrome.isPalindrome("racecar"));
        assertTrue(Palindrome.isPalindrome("level"));
        assertTrue(Palindrome.isPalindrome("madam"));
    }

    @Test
    @DisplayName("isPalindrome returns true for multi-word palindromes")
    void isPalindrome_shouldReturnTrue_forMultiWordPalindromes() {
        assertTrue(Palindrome.isPalindrome("a man a plan a canal panama"));
        assertTrue(Palindrome.isPalindrome("never odd or even"));
        assertTrue(Palindrome.isPalindrome("was it a car or a cat I saw"));
    }

    @Test
    @DisplayName("isPalindrome supports even-length palindromes")
    void isPalindrome_shouldReturnTrue_forEvenLengthPalindromes() {
        assertTrue(Palindrome.isPalindrome("noon"));
        assertTrue(Palindrome.isPalindrome("abba"));
        assertTrue(Palindrome.isPalindrome("redder"));
    }

    @Test
    @DisplayName("isPalindrome returns false for non-palindrome input")
    void isPalindrome_shouldReturnFalse_forNonPalindromeInput() {
        assertFalse(Palindrome.isPalindrome("hello"));
        assertFalse(Palindrome.isPalindrome("openai"));
        assertFalse(Palindrome.isPalindrome("java"));
    }


}
