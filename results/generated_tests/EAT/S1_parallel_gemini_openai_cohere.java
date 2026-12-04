package humaneval;

import humaneval.correct.EAT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EATTest {
    @Test
        void test_openai_0() {
            assertArrayEquals(new int[] {11, 4}, EAT.eat(5, 6, 10));
            assertArrayEquals(new int[] {12, 1}, EAT.eat(4, 8, 9));
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(new int[] {7, 0}, EAT.eat(2, 11, 5));
            assertArrayEquals(new int[] {8, 0}, EAT.eat(5, 10, 3));
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(new int[] {11, 0}, EAT.eat(1, 10, 10));
            assertArrayEquals(new int[] {15, 0}, EAT.eat(5, 10, 10));
        }

    @Test
        void test_openai_5() {
            int[] result = EAT.eat(3, 4, 5);
    
            assertNotNull(result);
            assertEquals(2, result.length);
        }

    @Test
        public void test_cohere_0() {
            int[] result = EAT.eat(5, 6, 10);
            assertArrayEquals(new int[] {11, 4}, result);
        }

    @Test
        public void test_cohere_1() {
            int[] result = EAT.eat(4, 8, 9);
            assertArrayEquals(new int[] {12, 1}, result);
        }

    @Test
        public void test_cohere_2() {
            int[] result = EAT.eat(1, 10, 10);
            assertArrayEquals(new int[] {11, 0}, result);
        }

    @Test
        public void test_cohere_3() {
            int[] result = EAT.eat(0, 0, 0);
            assertArrayEquals(new int[] {0, 0}, result);
    
            result = EAT.eat(1000, 1000, 1000);
            assertArrayEquals(new int[] {2000, 0}, result);
        }

    @Test
        public void test_cohere_4() {
            int[] result = EAT.eat(2, 11, 5);
            assertArrayEquals(new int[] {7, 0}, result);
    
            result = EAT.eat(500, 500, 500);
            assertArrayEquals(new int[] {1000, 0}, result);
        }
}
