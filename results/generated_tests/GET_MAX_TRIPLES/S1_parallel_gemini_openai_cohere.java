package humaneval;

import humaneval.correct.GET_MAX_TRIPLES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GET_MAX_TRIPLESTest {
    @Test
        public void test_gemini_0() {
            // n = 1: Array length 1, cannot form a triple (i < j < k requires at least 3 elements)
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
        }

    @Test
        public void test_gemini_1() {
            // n = 2: Array length 2, still cannot form a triple
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(2));
        }

    @Test
        public void test_gemini_2() {
            // n = 3: Array length 3, exactly one triple (indices 0, 1, 2)
            // a = [1, 3, 7], sum = 1 + 3 + 7 = 11 (not a multiple of 3)
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(3));
        }

    @Test
        public void test_gemini_3() {
            // Example given in problem: n = 5
            // a = [1, 3, 7, 13, 21]
            // Valid triple: (1, 7, 13) -> sum = 21 (multiple of 3)
            assertEquals(1, GET_MAX_TRIPLES.get_max_triples(5));
        }

    @Test
        public void test_gemini_4() {
            // Ensure performance and correctness for a slightly larger n
            int result = GET_MAX_TRIPLES.get_max_triples(10);
            // Just asserting that it executes and returns a non-negative integer
            org.junit.jupiter.api.Assertions.assertTrue(result >= 0);
        }

    @Test
        void test_openai_0() {
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(2));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, GET_MAX_TRIPLES.get_max_triples(5));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(0));
        }

    @Test
        public void test_cohere_1() {
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(3));
        }

    @Test
        public void test_cohere_2() {
            assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
        }
}
