package humaneval;

import humaneval.correct.NUMERICAL_LETTER_GRADE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NUMERICAL_LETTER_GRADETest {

    @Test
    void testNumericalLetterGrade() {
        double[] grades = {4.0, 3.5, 1.7, 2.0, 3.0};
        String[] expected = {"A+", "A-", "C-", "C+", "B+"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testBoundaryValues() {
        double[] grades = {3.7, 2.7, 1.7, 0.7, 0.0};
        String[] expected = {"A", "B", "C", "D", "E"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testEdgeCases() {
        double[] grades = {4.1, 3.8, 2.3, 1.0, -0.1};
        String[] expected = {"A+", "A", "B-", "D+", "E"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testEmptyInput() {
        double[] grades = {};
        String[] expected = {};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testNullInput() {
        double[] grades = null;
        assertThrows(NullPointerException.class, () -> NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades));
    }

    @Test
    void testNegativeNumbers() {
        double[] grades = {-1.0, -2.5, -3.0, -4.0};
        String[] expected = {"E", "E", "E", "E"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }
}