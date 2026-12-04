package humaneval;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import humaneval.correct.CHECK_IF_LAST_CHAR_IS_A_LETTER;

public class CHECK_IF_LAST_CHAR_IS_A_LETTERTest {

    @Test
    public void testApplePie() {
        // "apple pie" -> last char is 'e', but it's part of the word "pie" -> False
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple pie"));
    }

    @Test
    public void testApplePiE() {
        // "apple pi e" -> last char is 'e', and it is a single-character word -> True
        assertTrue(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple pi e"));
    }

    @Test
    public void testApplePiESpace() {
        // "apple pi e " -> last char is space -> False
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple pi e "));
    }

    @Test
    public void testEmptyString() {
        // "" -> empty string -> False
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter(""));
    }

    @Test
    public void testSingleLetter() {
        // "a" -> single letter, not part of a multi-letter word -> True
        assertTrue(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("a"));
    }

    @Test
    public void testSingleNonLetter() {
        // "1" or "!" -> last char is not an alphabetical character -> False
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("1"));
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("?"));
    }

    @Test
    public void testMultipleSpacesAtEnd() {
        // "apple e  " -> last char is space -> False
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple e  "));
    }

    @Test
    public void testUppercaseLetterAsStandaloneWord() {
        // "apple E" -> last char is 'E', single-character word -> True
        assertTrue(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple E"));
    }

    @Test
    public void testBoundaryCharactersToKillMutants() {
        // Testing characters just outside 'a' and 'z' boundaries to kill ConditionalsBoundaryMutator
        // '`' comes right before 'a' (ASCII 96 vs 97)
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple `"));
        // '{' comes right after 'z' (ASCII 123 vs 122)
        assertFalse(CHECK_IF_LAST_CHAR_IS_A_LETTER.check_if_last_char_is_a_letter("apple {"));
    }
}