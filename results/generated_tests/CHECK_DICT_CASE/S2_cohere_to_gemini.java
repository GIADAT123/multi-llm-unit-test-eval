package humaneval;

import humaneval.correct.CHECK_DICT_CASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;

public class CHECK_DICT_CASETest {

    @Test
    public void testCheckDictCase() {
        // Normal case: all keys in lowercase
        HashMap<Object, Object> dict1 = new HashMap<>();
        dict1.put("a", "apple");
        dict1.put("b", "banana");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict1));

        // Normal case: all keys in uppercase
        HashMap<Object, Object> dict2 = new HashMap<>();
        dict2.put("A", "APPLE");
        dict2.put("B", "BANANA");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict2));

        // Edge case: mixed case, should return false
        HashMap<Object, Object> dict3 = new HashMap<>();
        dict3.put("a", "apple");
        dict3.put("A", "Apple");
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict3));

        // Edge case: non-string key, should return false
        HashMap<Object, Object> dict4 = new HashMap<>();
        dict4.put("a", "apple");
        dict4.put(8, "banana");
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict4));

        // Edge case: empty dictionary, should return false
        HashMap<Object, Object> dict5 = new HashMap<>();
        assertFalse(CHECK_DICT_CASE.check_dict_case(dict5));

        // Boundary value: single key, lowercase
        HashMap<Object, Object> dict6 = new HashMap<>();
        dict6.put("a", "apple");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict6));

        // Boundary value: single key, uppercase
        HashMap<Object, Object> dict7 = new HashMap<>();
        dict7.put("A", "APPLE");
        assertTrue(CHECK_DICT_CASE.check_dict_case(dict7));
    }
}