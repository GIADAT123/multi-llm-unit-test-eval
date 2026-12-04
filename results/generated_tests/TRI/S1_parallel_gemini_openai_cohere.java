package humaneval;

import humaneval.correct.TRI;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRITest {
    @Test
        public void test_gemini_0() {
            // n = 0, should return a list of the first 0 + 1 = 1 number: [1]
            int[] expected = {1};
            assertArrayEquals(expected, TRI.tri(0));
        }

    @Test
        public void test_gemini_1() {
            // n = 1, should return the first 2 numbers: [1, 3]
            int[] expected = {1, 3};
            assertArrayEquals(expected, TRI.tri(1));
        }

    @Test
        public void test_gemini_2() {
            // n = 2, sequence indices 0 to 2
            // tri(0) = 1
            // tri(1) = 3
            // tri(2) = 2 / 2 + 1 = 2
            int[] expected = {1, 3, 2};
            assertArrayEquals(expected, TRI.tri(2));
        }

    @Test
        public void test_gemini_3() {
            // Example from problem description: tri(3) = [1, 3, 2, 8]
            int[] expected = {1, 3, 2, 8};
            assertArrayEquals(expected, TRI.tri(3));
        }

    @Test
        public void test_gemini_4() {
            // n = 4, indices 0 to 4
            // tri(0) = 1
            // tri(1) = 3
            // tri(2) = 2
            // tri(3) = 8
            // tri(4) = 4 / 2 + 1 = 3
            int[] expected = {1, 3, 2, 8, 3};
            assertArrayEquals(expected, TRI.tri(4));
        }

    @Test
        public void test_gemini_5() {
            // Testing a slightly larger n to ensure loop execution and correctness for mixed even/odd indices
            int[] result = TRI.tri(5);
            assertEquals(6, result.length);
            assertEquals(1, result[0]);
            assertEquals(3, result[1]);
            assertEquals(2, result[2]);
            assertEquals(8, result[3]);
            assertEquals(3, result[4]);
            // For i = 5 (odd): sequence[4] + sequence[3] + (5 + 3) / 2 = 3 + 8 + 4 = 15
            assertEquals(15, result[5]);
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(new int[]{1, 3, 2, 8}, TRI.tri(3));
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(new int[]{1}, TRI.tri(0));
            assertArrayEquals(new int[]{1, 3}, TRI.tri(1));
            assertArrayEquals(new int[]{1, 3, 2}, TRI.tri(2));
        }

    @Test
        void test_openai_3() {
            for (int n = 0; n <= 10; n++) {
                assertEquals(n + 1, TRI.tri(n).length);
            }
        }

    @Test
        public void test_cohere_0() {
            int[] expected = {1, 3, 2, 8};
            int[] actual = TRI.tri(3);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            int[] expected = {1};
            int[] actual = TRI.tri(0);
            assertArrayEquals(expected, actual);
        }
}
