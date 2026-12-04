package humaneval;

import humaneval.correct.FIBFIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIBFIBTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, FIBFIB.fibfib(0));
            assertEquals(0, FIBFIB.fibfib(1));
            assertEquals(1, FIBFIB.fibfib(2));
        }

    @Test
        public void test_gemini_1() {
            // fibfib(3) = fibfib(2) + fibfib(1) + fibfib(0) = 1 + 0 + 0 = 1
            assertEquals(1, FIBFIB.fibfib(3));
            
            // fibfib(4) = fibfib(3) + fibfib(2) + fibfib(1) = 1 + 1 + 0 = 2
            assertEquals(2, FIBFIB.fibfib(4));
            
            // fibfib(5) = fibfib(4) + fibfib(3) + fibfib(2) = 2 + 1 + 1 = 4
            assertEquals(4, FIBFIB.fibfib(5));
        }

    @Test
        public void test_gemini_2() {
            // As given in docstring: fibfib(8) == 24
            assertEquals(24, FIBFIB.fibfib(8));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, FIBFIB.fibfib(3));
            assertEquals(2, FIBFIB.fibfib(4));
            assertEquals(4, FIBFIB.fibfib(5));
            assertEquals(7, FIBFIB.fibfib(6));
            assertEquals(13, FIBFIB.fibfib(7));
            assertEquals(24, FIBFIB.fibfib(8));
            assertEquals(44, FIBFIB.fibfib(9));
            assertEquals(81, FIBFIB.fibfib(10));
        }

    @Test
        void test_openai_2() {
            for (int n = 3; n <= 10; n++) {
                assertEquals(
                        FIBFIB.fibfib(n - 1) + FIBFIB.fibfib(n - 2) + FIBFIB.fibfib(n - 3),
                        FIBFIB.fibfib(n),
                        "Recurrence should hold for n=" + n
                );
            }
        }

    @Test
        void test_cohere_0() {
            assertEquals(0, FIBFIB.fibfib(1));
            assertEquals(4, FIBFIB.fibfib(5));
            assertEquals(24, FIBFIB.fibfib(8));
        }
}
