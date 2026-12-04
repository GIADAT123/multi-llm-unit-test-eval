package humaneval;

import humaneval.correct.CHECK_DICT_CASE;
import java.util.HashMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CHECK_DICT_CASETest {

    @Test
    void acceptsKeysThatAreAllLowercase() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put("b", "banana");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void acceptsKeysThatAreAllUppercase() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("STATE", "NC");
        dict.put("ZIP", "12345");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsMixedCaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("Name", "John");
        dict.put("Age", "36");
        dict.put("City", "Houston");

        assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsMixtureOfLowercaseAndUppercaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put("A", "banana");
        dict.put("B", "blueberry");

        assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsNonStringKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put(8, "banana");

        assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsEmptyDictionary() {
        assertFalse(CHECK_DICT_CASE.check_dict_case(new HashMap<>()));
    }

    @Test
    void acceptsSingleLowercaseKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("key", null);

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void acceptsSingleUppercaseKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("KEY", "value");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsKeyContainingBothCases() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("Key", "value");

        assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void acceptsEmptyStringKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("", "value");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsNullKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put(null, "value");

        assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void rejectsNullDictionary() {
        assertThrows(NullPointerException.class,
                () -> CHECK_DICT_CASE.check_dict_case(null));
    }

    @Test
    void valuesDoNotAffectCaseClassification() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("alpha", 42);
        dict.put("beta", null);

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void acceptsUnicodeLettersWhenTheyAreConsistentlyLowercase() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("école", "school");
        dict.put("mañana", "tomorrow");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }

    @Test
    void acceptsUnicodeLettersWhenTheyAreConsistentlyUppercase() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("ÉCOLE", "school");
        dict.put("MAÑANA", "tomorrow");

        assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
    }
}