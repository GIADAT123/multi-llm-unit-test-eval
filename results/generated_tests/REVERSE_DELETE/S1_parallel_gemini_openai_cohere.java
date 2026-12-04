package humaneval;

import humaneval.correct.REVERSE_DELETE;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class REVERSE_DELETETest {
    @Test
        public void test_gemini_0() {
            String s = "abcde";
            String c = "ae";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals(2, result.size());
            assertEquals("bcd", result.get(0));
            assertEquals(false, result.get(1));
        }

    @Test
        public void test_gemini_1() {
            String s = "abcdef";
            String c = "b";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals(2, result.size());
            assertEquals("acdef", result.get(0));
            assertEquals(false, result.get(1));
        }

    @Test
        public void test_gemini_2() {
            String s = "abcdedcba";
            String c = "ab";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals(2, result.size());
            assertEquals("cdedc", result.get(0));
            assertEquals(true, result.get(1));
        }

    @Test
        public void test_gemini_3() {
            String s = "racecar";
            String c = "xyz";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals("racecar", result.get(0));
            assertEquals(true, result.get(1));
        }

    @Test
        public void test_gemini_4() {
            String s = "";
            String c = "abc";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals("", result.get(0));
            assertEquals(true, result.get(1));
        }

    @Test
        public void test_gemini_5() {
            String s = "aba";
            String c = "";
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            
            assertEquals("aba", result.get(0));
            assertEquals(true, result.get(1));
        }

    @Test
        void test_openai_0() {
            assertResult("bcd", false, REVERSE_DELETE.reverse_delete("abcde", "ae"));
            assertResult("acdef", false, REVERSE_DELETE.reverse_delete("abcdef", "b"));
            assertResult("cdedc", true, REVERSE_DELETE.reverse_delete("abcdedcba", "ab"));
        }

    @Test
        void test_openai_1() {
            assertResult("racecar", true, REVERSE_DELETE.reverse_delete("racecar", "xyz"));
            assertResult("hello", false, REVERSE_DELETE.reverse_delete("hello", "xyz"));
        }

    @Test
        void test_openai_2() {
            assertResult("", true, REVERSE_DELETE.reverse_delete("aaaa", "a"));
            assertResult("", true, REVERSE_DELETE.reverse_delete("abc", "cba"));
        }

    @Test
        void test_openai_3() {
            assertResult("", true, REVERSE_DELETE.reverse_delete("", ""));
            assertResult("abc", false, REVERSE_DELETE.reverse_delete("abc", ""));
            assertResult("", true, REVERSE_DELETE.reverse_delete("", "abc"));
        }

    @Test
        void test_openai_4() {
            assertResult("x", true, REVERSE_DELETE.reverse_delete("axb", "ab"));
            assertResult("a", true, REVERSE_DELETE.reverse_delete("a", ""));
        }

    @Test
        void test_openai_5() {
            assertResult("A", true, REVERSE_DELETE.reverse_delete("Aa", "a"));
            assertResult("b", true, REVERSE_DELETE.reverse_delete("a-b", "a-"));
        }

    @Test
        void test_openai_6() {
            assertResult("abccba", true, REVERSE_DELETE.reverse_delete("axbcxcba", "x"));
            assertResult("abb", false, REVERSE_DELETE.reverse_delete("ababb", "a"));
        }

    @Test
        void test_openai_7() {
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete("aba", "");
    
            assertEquals(2, result.size());
            assertInstanceOf(String.class, result.get(0));
            assertInstanceOf(Boolean.class, result.get(1));
            assertEquals("aba", result.get(0));
            assertEquals(Boolean.TRUE, result.get(1));
        }

    @Test
        public void test_cohere_0() {
            // Normal case
            String s = "abcde";
            String c = "ae";
            ArrayList<Object> expected = new ArrayList<>();
            expected.add("bcd");
            expected.add(false);
            ArrayList<Object> result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
    
            // Boundary value: empty string
            s = "";
            c = "ae";
            expected = new ArrayList<>();
            expected.add("");
            expected.add(true);
            result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
    
            // Edge case: single character string
            s = "a";
            c = "b";
            expected = new ArrayList<>();
            expected.add("a");
            expected.add(true);
            result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
    
            // Edge case: palindrome string
            s = "abcdedcba";
            c = "ab";
            expected = new ArrayList<>();
            expected.add("cdedc");
            expected.add(true);
            result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
    
            // Edge case: string with all characters in c
            s = "abcde";
            c = "abcde";
            expected = new ArrayList<>();
            expected.add("");
            expected.add(true);
            result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
    
            // Edge case: string with no characters in c
            s = "abcde";
            c = "";
            expected = new ArrayList<>();
            expected.add("abcde");
            expected.add(false);
            result = REVERSE_DELETE.reverse_delete(s, c);
            assertEquals(expected, result);
        }
}
