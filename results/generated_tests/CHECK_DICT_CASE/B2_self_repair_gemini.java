package humaneval;

import humaneval.correct.CHECK_DICT_CASE;
import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

public class CHECK_DICT_CASETest {

    @Test
    public void testEmptyDictionary() {
        HashMap<Object, Object> dict = new HashMap<>();
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Empty dictionary should return false.");
    }

    @Test
    public void testAllLowerCaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put("b", "banana");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "All lower case string keys should return true.");
    }

    @Test
    public void testAllUpperCaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("STATE", "NC");
        dict.put("ZIP", "12345");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "All upper case string keys should return true.");
    }

    @Test
    public void testMixedCaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put("A", "banana");
        dict.put("B", "banana");
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Mixed upper and lower case keys should return false.");
    }

    @Test
    public void testTitleCaseKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("Name", "John");
        dict.put("Age", "36");
        dict.put("City", "Houston");
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Title case (neither fully upper nor fully lower) keys should return false.");
    }

    @Test
    public void testNonStringKeys() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("a", "apple");
        dict.put(8, "banana");
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Dictionary containing non-string keys should return false.");
    }

    @Test
    public void testSingleLowerCaseKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("key", "value");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "Single lower case key should return true.");
    }

    @Test
    public void testSingleUpperCaseKey() {
        HashMap<Object, Object> dict = new HashMap<>();
        dict.put("KEY", "value");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "Single upper case key should return true.");
    }
}