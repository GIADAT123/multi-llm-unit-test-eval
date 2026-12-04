package humaneval;

import humaneval.correct.CHOOSE_NUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CHOOSE_NUMTest {
    @Test
        void test_openai_0() {
            assertEquals(14, CHOOSE_NUM.choose_num(12, 15));
            assertEquals(8, CHOOSE_NUM.choose_num(3, 8));
            assertEquals(6, CHOOSE_NUM.choose_num(4, 7));
            assertEquals(2, CHOOSE_NUM.choose_num(1, 3));
        }

    @Test
        void test_openai_1() {
            assertEquals(4, CHOOSE_NUM.choose_num(4, 4));
            assertEquals(-1, CHOOSE_NUM.choose_num(5, 5));
        }

    @Test
        void test_openai_2() {
            assertEquals(-1, CHOOSE_NUM.choose_num(13, 12));
            assertEquals(-1, CHOOSE_NUM.choose_num(8, 2));
        }

    @Test
        void test_openai_3() {
            assertEquals(2, CHOOSE_NUM.choose_num(1, 2));
            assertEquals(-1, CHOOSE_NUM.choose_num(1, 1));
        }

    @Test
        void test_openai_4() {
            assertEquals(-4, CHOOSE_NUM.choose_num(-5, -3));
            assertEquals(-2, CHOOSE_NUM.choose_num(-5, -2));
            assertEquals(-1, CHOOSE_NUM.choose_num(-2, -3));
            assertEquals(-1, CHOOSE_NUM.choose_num(-3, -3));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, CHOOSE_NUM.choose_num(-3, 1));
            assertEquals(0, CHOOSE_NUM.choose_num(-3, 0));
        }

    @Test
        void test_openai_6() {
            assertEquals(0, CHOOSE_NUM.choose_num(0, 0));
            assertEquals(-1, CHOOSE_NUM.choose_num(1, 0));
        }

    @Test
        void test_cohere_0() {
            assertEquals(14, CHOOSE_NUM.choose_num(12, 15));
            assertEquals(12, CHOOSE_NUM.choose_num(12, 12));
            assertEquals(10, CHOOSE_NUM.choose_num(10, 10));
            assertEquals(20, CHOOSE_NUM.choose_num(15, 20));
        }

    @Test
        void test_cohere_3() {
            assertEquals(-1, CHOOSE_NUM.choose_num(13, 12));
            assertEquals(-1, CHOOSE_NUM.choose_num(100, 99));
            assertEquals(-1, CHOOSE_NUM.choose_num(1000, 999));
        }
}
