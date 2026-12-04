package humaneval;

import humaneval.correct.CHECK_IF_LAST_CHAR_IS_A_LETTER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CHECK_IF_LAST_CHAR_IS_A_LETTERTest {

    @Test
    void testCheckIfLastCharIsALetter() {
        CHECK_IF_LAST_CHAR_IS_A_LETTER checker = new CHECK_IF_LAST_CHAR_IS_A_LETTER();
        
        // Normal cases
        assertTrue(checker.check_if_last_char_is_a_letter("apple pi e"));
        assertFalse(checker.check_if_last_char_is_a_letter("apple pie"));
        assertFalse(checker.check_if_last_char_is_a_letter("apple pi e "));
        assertFalse(checker.check_if_last_char_is_a_letter(""));
        
        // Boundary values
        assertTrue(checker.check_if_last_char_is_a_letter("a"));
        assertTrue(checker.check_if_last_char_is_a_letter("z"));
        assertFalse(checker.check_if_last_char_is_a_letter("0"));
        assertFalse(checker.check_if_last_char_is_a_letter("9"));
        assertFalse(checker.check_if_last_char_is_a_letter("!"));
        assertFalse(checker.check_if_last_char_is_a_letter(" "));
        
        // Edge cases
        assertFalse(checker.check_if_last_char_is_a_letter("apple pi e  "));
        assertFalse(checker.check_if_last_char_is_a_letter("apple pi e 1"));
        assertFalse(checker.check_if_last_char_is_a_letter("apple pi e!"));
        assertFalse(checker.check_if_last_char_is_a_letter("apple pi e "));
        
        // Empty/null inputs
        assertFalse(checker.check_if_last_char_is_a_letter(null));
        assertFalse(checker.check_if_last_char_is_a_letter(""));
    }
}