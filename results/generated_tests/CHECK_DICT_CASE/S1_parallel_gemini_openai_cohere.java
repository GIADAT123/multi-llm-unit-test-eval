package humaneval;

import humaneval.correct.CHECK_DICT_CASE;
import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CHECK_DICT_CASETest {
    @Test
        public void test_gemini_0() {
            HashMap<Object, Object> dict = new HashMap<>();
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Empty dictionary should return false.");
        }

    @Test
        public void test_gemini_1() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put("b", "banana");
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "All lower case string keys should return true.");
        }

    @Test
        public void test_gemini_2() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("STATE", "NC");
            dict.put("ZIP", "12345");
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "All upper case string keys should return true.");
        }

    @Test
        public void test_gemini_3() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put("A", "banana");
            dict.put("B", "banana");
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Mixed upper and lower case keys should return false.");
        }

    @Test
        public void test_gemini_4() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("Name", "John");
            dict.put("Age", "36");
            dict.put("City", "Houston");
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Title case (neither fully upper nor fully lower) keys should return false.");
        }

    @Test
        public void test_gemini_5() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put(8, "banana");
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict), "Dictionary containing non-string keys should return false.");
        }

    @Test
        public void test_gemini_6() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("key", "value");
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "Single lower case key should return true.");
        }

    @Test
        public void test_gemini_7() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("KEY", "value");
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict), "Single upper case key should return true.");
        }

    @Test
        void test_openai_0() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put("b", "banana");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_1() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("STATE", "NC");
            dict.put("ZIP", "12345");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_2() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("Name", "John");
            dict.put("Age", "36");
            dict.put("City", "Houston");
    
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_3() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put("A", "banana");
            dict.put("B", "blueberry");
    
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_4() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("a", "apple");
            dict.put(8, "banana");
    
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_5() {
            assertFalse(CHECK_DICT_CASE.check_dict_case(new HashMap<>()));
        }

    @Test
        void test_openai_6() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("key", null);
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_7() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("KEY", "value");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_8() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("Key", "value");
    
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_9() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("", "value");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_10() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put(null, "value");
    
            assertFalse(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_11() {
            assertThrows(NullPointerException.class,
                    () -> CHECK_DICT_CASE.check_dict_case(null));
        }

    @Test
        void test_openai_12() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("alpha", 42);
            dict.put("beta", null);
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_13() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("école", "school");
            dict.put("mañana", "tomorrow");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        void test_openai_14() {
            HashMap<Object, Object> dict = new HashMap<>();
            dict.put("ÉCOLE", "school");
            dict.put("MAÑANA", "tomorrow");
    
            assertTrue(CHECK_DICT_CASE.check_dict_case(dict));
        }

    @Test
        public void test_cohere_0() {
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
