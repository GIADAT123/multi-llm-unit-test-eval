package humaneval;

import humaneval.correct.NUMERICAL_LETTER_GRADE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NUMERICAL_LETTER_GRADETest {
    @Test
        public void test_gemini_0() {
            double[] grades = {4.0, 3.0, 1.7, 2.0, 3.5};
            String[] expected = {"A+", "B", "C-", "C", "A-"};
            String[] actual = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            double[] grades = {};
            String[] expected = {};
            String[] actual = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            assertEquals("A+", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{4.0})[0]);
            assertEquals("A", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{3.8})[0]);
            assertEquals("E", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{0.0})[0]);
            assertEquals("E", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{-1.0})[0]);
        }

    @Test
        void test_openai_0() {
            double[] grades = {4.0, 3.0, 1.7, 2.0, 3.5};
    
            assertArrayEquals(
                    new String[]{"A+", "B", "C-", "C", "A-"},
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades)
            );
        }

    @Test
        void test_openai_1() {
            double[] grades = {3.9, 3.5, 3.2, 2.9, 2.5, 2.1, 1.9, 1.5, 1.1, 0.9, 0.5, 0.0};
    
            assertArrayEquals(
                    new String[]{"A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-", "E"},
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades)
            );
        }

    @Test
        void test_openai_2() {
            double[] grades = {3.7, 3.3, 3.0, 2.7, 2.3, 2.0, 1.7, 1.3, 1.0, 0.7};
    
            assertArrayEquals(
                    new String[]{"A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-"},
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades)
            );
        }

    @Test
        void test_openai_3() {
            double[] grades = {
                    Math.nextUp(3.7), Math.nextUp(3.3), Math.nextUp(3.0),
                    Math.nextUp(2.7), Math.nextUp(2.3), Math.nextUp(2.0),
                    Math.nextUp(1.7), Math.nextUp(1.3), Math.nextUp(1.0),
                    Math.nextUp(0.7), Math.nextUp(0.0)
            };
    
            assertArrayEquals(
                    new String[]{"A", "A-", "B+", "B", "B-", "C+", "C", "C-", "D+", "D", "D-"},
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades)
            );
        }

    @Test
        void test_openai_4() {
            double[] grades = {-4.0, -0.1, 0.0, 4.0, 4.1};
    
            assertArrayEquals(
                    new String[]{"E", "E", "E", "A+", "A"},
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades)
            );
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(
                    new String[0],
                    NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[0])
            );
        }

    @Test
        void test_openai_6() {
            assertThrows(
                    NullPointerException.class,
                    () -> NUMERICAL_LETTER_GRADE.numerical_letter_grade(null)
            );
        }

    @Test
        void test_cohere_3() {
            double[] grades = {};
            String[] expected = {};
            String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
            assertArrayEquals(expected, result);
        }

    @Test
        void test_cohere_4() {
            double[] grades = null;
            assertThrows(NullPointerException.class, () -> NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades));
        }

    @Test
        void test_cohere_5() {
            double[] grades = {-1.0, -2.5, -3.0, -4.0};
            String[] expected = {"E", "E", "E", "E"};
            String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
            assertArrayEquals(expected, result);
        }
}
