package humaneval;

import humaneval.correct.FIB4;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FIB4Test {
    @Test
        public void test_gemini_0() {
            assertEquals(0, FIB4.fib4(0), "fib4(0) should be 0");
            assertEquals(0, FIB4.fib4(1), "fib4(1) should be 0");
            assertEquals(2, FIB4.fib4(2), "fib4(2) should be 2");
            assertEquals(0, FIB4.fib4(3), "fib4(3) should be 0");
        }

    @Test
        public void test_gemini_1() {
            // fib4(4) = fib4(3) + fib4(2) + fib4(1) + fib4(0) = 0 + 2 + 0 + 0 = 2
            assertEquals(2, FIB4.fib4(4), "fib4(4) should be 2");
            // fib4(5) = fib4(4) + fib4(3) + fib4(2) + fib4(1) = 2 + 0 + 2 + 0 = 4
            assertEquals(4, FIB4.fib4(5), "fib4(5) should be 4");
            // fib4(6) = fib4(5) + fib4(4) + fib4(3) + fib4(2) = 4 + 2 + 0 + 2 = 8
            assertEquals(8, FIB4.fib4(6), "fib4(6) should be 8");
            // fib4(7) = fib4(6) + fib4(5) + fib4(4) + fib4(3) = 8 + 4 + 2 + 0 = 14
            assertEquals(14, FIB4.fib4(7), "fib4(7) should be 14");
        }

    @Test
        public void test_gemini_2() {
            // fib4(8) = 14 + 8 + 4 + 2 = 28
            assertEquals(28, FIB4.fib4(8), "fib4(8) should be 28");
            
            // fib4(10) calculation:
            // n=8: 28
            // n=9: 28 + 14 + 8 + 4 = 54
            // n=10: 54 + 28 + 14 + 8 = 104
            assertEquals(104, FIB4.fib4(10), "fib4(10) should be 104");
        }

    @Test
        public void test_gemini_3() {
            // Depending on implementation, negative inputs for index n typically throw an IndexOutOfBoundsException
            // or lead to unexpected behavior since the method accesses result.get(n) for n < 4.
            // For n < 4, it directly returns result.get(n). If n < 0, result.get(n) throws IndexOutOfBoundsException.
            assertThrows(IndexOutOfBoundsException.class, () -> {
                FIB4.fib4(-1);
            }, "Negative input should throw IndexOutOfBoundsException");
        }

    @Test
        void test_openai_0() {
            assertEquals(0, FIB4.fib4(0));
            assertEquals(0, FIB4.fib4(1));
            assertEquals(2, FIB4.fib4(2));
            assertEquals(0, FIB4.fib4(3));
        }

    @Test
        void test_openai_1() {
            assertEquals(4, FIB4.fib4(5));
            assertEquals(8, FIB4.fib4(6));
            assertEquals(14, FIB4.fib4(7));
        }

    @Test
        void test_openai_3() {
            int previousFour = 0; // fib4(0)
            int previousThree = 0; // fib4(1)
            int previousTwo = 2; // fib4(2)
            int previousOne = 0; // fib4(3)
    
            for (int n = 4; n <= 20; n++) {
                int current = previousOne + previousTwo + previousThree + previousFour;
                assertEquals(current, FIB4.fib4(n), "Unexpected value for n = " + n);
    
                previousFour = previousThree;
                previousThree = previousTwo;
                previousTwo = previousOne;
                previousOne = current;
            }
        }

    @Test
        void test_openai_4() {
            assertThrows(IndexOutOfBoundsException.class, () -> FIB4.fib4(-1));
        }

    @Test
        public void test_cohere_0() {
            assertEquals(0, FIB4.fib4(0));
            assertEquals(0, FIB4.fib4(1));
            assertEquals(2, FIB4.fib4(2));
            assertEquals(0, FIB4.fib4(3));
            assertEquals(4, FIB4.fib4(5));
            assertEquals(8, FIB4.fib4(6));
            assertEquals(14, FIB4.fib4(7));
        }
}
