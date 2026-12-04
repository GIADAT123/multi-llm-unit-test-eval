package humaneval;

import humaneval.correct.FIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIBTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, FIB.fib(0));
            assertEquals(1, FIB.fib(1));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(1, FIB.fib(2));
            assertEquals(2, FIB.fib(3));
            assertEquals(3, FIB.fib(4));
            assertEquals(5, FIB.fib(5));
            assertEquals(8, FIB.fib(6));
            assertEquals(13, FIB.fib(7));
            assertEquals(21, FIB.fib(8)); // From docstring example
            assertEquals(55, FIB.fib(10)); // From docstring example
        }

    @Test
        public void test_gemini_2() {
            // Based on the current recursive implementation, negative inputs lead to infinite recursion (StackOverflowError)
            // or if tested within limits, checking how it handles boundaries or negative values if applicable.
            // Since standard Fibonacci is defined for n >= 0, we can assert behavior for n < 0 if needed, 
            // but given the simple implementation, it will result in a StackOverflowError. 
            // Therefore, we stick to valid domain boundaries and standard positive integers.
            assertEquals(34, FIB.fib(9));
        }

    @Test
        void test_openai_0() {
            assertEquals(55, FIB.fib(10));
            assertEquals(1, FIB.fib(1));
            assertEquals(21, FIB.fib(8));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, FIB.fib(0));
            assertEquals(1, FIB.fib(2));
        }

    @Test
        void test_openai_2() {
            int[] expected = {0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55};
    
            for (int n = 0; n < expected.length; n++) {
                assertEquals(expected[n], FIB.fib(n), "fib(" + n + ")");
            }
        }

    @Test
        void test_openai_3() {
            assertThrows(StackOverflowError.class, () -> FIB.fib(-1));
        }

    @Test
        void test_cohere_1() {
            assertEquals(0, FIB.fib(0));
            assertEquals(1, FIB.fib(1));
            assertEquals(1, FIB.fib(2));
        }
}
