package humaneval;

import humaneval.correct.TRIANGLE_AREA;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIANGLE_AREATest {
    @Test
        public void test_gemini_0() {
            // Given in prompt: triangle_area(5, 3) -> 7.5
            assertEquals(7.5, TRIANGLE_AREA.triangle_area(5.0, 3.0), 1e-5);
        }

    @Test
        public void test_gemini_1() {
            assertEquals(10.0, TRIANGLE_AREA.triangle_area(4.0, 5.0), 1e-5);
        }

    @Test
        public void test_gemini_2() {
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(0.0, 5.0), 1e-5);
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(5.0, 0.0), 1e-5);
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(0.0, 0.0), 1e-5);
        }

    @Test
        public void test_gemini_3() {
            assertEquals(3.125, TRIANGLE_AREA.triangle_area(2.5, 2.5), 1e-5);
        }

    @Test
        public void test_gemini_4() {
            double side = 1e6;
            double height = 2e6;
            assertEquals(1e12, TRIANGLE_AREA.triangle_area(side, height), 1e-5);
        }

    @Test
        void test_openai_0() {
            assertEquals(7.5, TRIANGLE_AREA.triangle_area(5, 3), 0.0);
        }

    @Test
        void test_openai_1() {
            assertEquals(6.0, TRIANGLE_AREA.triangle_area(4, 3), 0.0);
            assertEquals(0.5, TRIANGLE_AREA.triangle_area(1, 1), 0.0);
            assertEquals(25.0, TRIANGLE_AREA.triangle_area(10, 5), 0.0);
        }

    @Test
        void test_openai_2() {
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(0, 5), 0.0);
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(5, 0), 0.0);
            assertEquals(0.0, TRIANGLE_AREA.triangle_area(0, 0), 0.0);
        }

    @Test
        void test_openai_3() {
            assertEquals(-7.5, TRIANGLE_AREA.triangle_area(-5, 3), 0.0);
            assertEquals(-7.5, TRIANGLE_AREA.triangle_area(5, -3), 0.0);
            assertEquals(7.5, TRIANGLE_AREA.triangle_area(-5, -3), 0.0);
        }

    @Test
        void test_openai_4() {
            assertEquals(0.375, TRIANGLE_AREA.triangle_area(1.5, 0.5), 0.0);
            assertEquals(0.0625, TRIANGLE_AREA.triangle_area(0.25, 0.5), 0.0);
        }
}
