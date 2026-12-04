package humaneval;

import humaneval.correct.TRIANGLE_AREA_2;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TRIANGLE_AREA_2Test {
    @Test
        public void test_gemini_0() {
            // Example from comments: 3, 4, 5 -> Area 6.00
            double area = TRIANGLE_AREA_2.triangle_area_2(3, 4, 5);
            assertEquals(6.00, area, 0.001);
        }

    @Test
        public void test_gemini_1() {
            // Equilateral triangle with side 4
            // s = 6, area = sqrt(6 * 2 * 2 * 2) = sqrt(48) = 6.9282... -> 6.93
            double area = TRIANGLE_AREA_2.triangle_area_2(4, 4, 4);
            assertEquals(6.93, area, 0.001);
        }

    @Test
        public void test_gemini_2() {
            double area = TRIANGLE_AREA_2.triangle_area_2(5.0, 5.0, 6.0);
            // s = 8, area = sqrt(8 * 3 * 3 * 2) = sqrt(144) = 12.00
            assertEquals(12.00, area, 0.001);
        }

    @Test
        public void test_gemini_3() {
            // Example from comments: 1, 2, 10 -> -1
            double area = TRIANGLE_AREA_2.triangle_area_2(1, 2, 10);
            assertEquals(-1.0, area, 0.001);
        }

    @Test
        public void test_gemini_4() {
            // a + b == c
            double area = TRIANGLE_AREA_2.triangle_area_2(2, 3, 5);
            assertEquals(-1.0, area, 0.001);
        }

    @Test
        public void test_gemini_5() {
            // a + b < c
            double area = TRIANGLE_AREA_2.triangle_area_2(1, 1, 3);
            assertEquals(-1.0, area, 0.001);
        }

    @Test
        public void test_gemini_6() {
            double area = TRIANGLE_AREA_2.triangle_area_2(0, 0, 0);
            assertEquals(-1.0, area, 0.001);
        }

    @Test
        public void test_gemini_7() {
            // Negative lengths cannot form a valid triangle
            double area = TRIANGLE_AREA_2.triangle_area_2(-3, 4, 5);
            assertEquals(-1.0, area, 0.001);
        }

    @Test
        void test_openai_0() {
            assertEquals(6.00, TRIANGLE_AREA_2.triangle_area_2(3, 4, 5), 0.0);
            assertEquals(12.00, TRIANGLE_AREA_2.triangle_area_2(5, 5, 6), 0.0);
            assertEquals(43.30, TRIANGLE_AREA_2.triangle_area_2(10, 10, 10), 0.0);
        }

    @Test
        void test_openai_1() {
            // A 3-4-5 triangle has an exact area of 6; scaling all sides by 1.01
            // produces an area of 6.1206, which rounds to 6.12.
            assertEquals(6.12, TRIANGLE_AREA_2.triangle_area_2(3.03, 4.04, 5.05), 0.0);
        }

    @Test
        void test_openai_2() {
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 2, 3), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 3, 2), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(3, 1, 2), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(1, 2, 10), 0.0);
        }

    @Test
        void test_openai_4() {
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(0, 1, 1), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(-1, 2, 2), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(2, -1, 2), 0.0);
            assertEquals(-1.0, TRIANGLE_AREA_2.triangle_area_2(2, 2, -1), 0.0);
        }

    @Test
        public void test_cohere_0() {
            assertEquals(6.00, TRIANGLE_AREA_2.triangle_area_2(3, 4, 5), 0.01);
        }

    @Test
        public void test_cohere_1() {
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 2, 10));
        }

    @Test
        public void test_cohere_3() {
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 1, 3));
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(2, 2, 4));
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(3, 3, 6));
        }

    @Test
        public void test_cohere_4() {
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(-1, 2, 3));
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, -2, 3));
            assertEquals(-1, TRIANGLE_AREA_2.triangle_area_2(1, 2, -3));
        }
}
