import Task1.PalindromeChecker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PalindromeCheckerTest {
    private PalindromeChecker p;
    @BeforeEach
    void setup(){ p = new PalindromeChecker(); }

    @Test
    public void testIsPalindrome() {
        assertTrue(p.isPalindrome("radar"));
        assertTrue(p.isPalindrome("A man, a plan, a canal, Panama"));
        assertFalse(p.isPalindrome("hello"));
        assertFalse(p.isPalindrome("openai"));
    }

    @Test void nonPalindromes() {
        assertFalse(p.isPalindrome("hello"));
        assertFalse(p.isPalindrome("openai"));
        assertFalse(p.isPalindrome("12310"));
    }

    @Test void edgeCases() {
        assertTrue(p.isPalindrome(""));
        assertFalse(p.isPalindrome(null));
        assertTrue(p.isPalindrome(" . , "));
        assertTrue(p.isPalindrome("Är poiko ok? I op rä"));
        assertFalse(p.isPalindrome("Är poika ok? I op rä"));
    }
}
