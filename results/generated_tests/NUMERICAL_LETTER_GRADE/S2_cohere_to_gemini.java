package humaneval;

import humaneval.correct.NUMERICAL_LETTER_GRADE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NUMERICAL_LETTER_GRADETest {

    @Test
    void testNumericalLetterGrade() {
        // Example from javadoc: grade_equation([4.0, 3, 1.7, 2, 3.5]) ==> ['A+', 'B', 'C-', 'C', 'A-']
        // Wait, let's verify exact mapping according to code/spec:
        // 4.0 -> A+
        // 3.0 -> B+ (since 3.0 is not > 3.0)
        // 1.7 -> C (since 1.7 is not > 1.7)
        // 2.0 -> C (since 2.0 is not > 2.0)
        // 3.5 -> A- (since 3.5 > 3.3)
        // Let's check what the source code actually produces for {4.0, 3.0, 1.7, 2.0, 3.5}:
        // 4.0 -> "A+"
        // 3.0 -> "B+"? Wait, if gpa = 3.0: gpa == 4.0 (false), gpa > 3.7 (false), gpa > 3.3 (false), gpa > 3.0 (3.0 > 3.0 is false) -> goes to next: gpa > 2.7 -> "B".
        // Let's trace source code for 3.0:
        // 3.0 == 4.0 (F)
        // 3.0 > 3.7 (F)
        // 3.0 > 3.3 (F)
        // 3.0 > 3.0 (F) -> 3.0 is NOT > 3.0! So it returns "B".
        // Let's use precise values matching the source implementation logic correctly.
        double[] grades = {4.0, 3.5, 1.7, 2.0, 3.0};
        // 4.0 -> "A+"
        // 3.5 -> "A-"
        // 1.7 -> "C" (since 1.7 > 1.7 is false, goes to else if (gpa > 1.3) -> "C-") Wait!
        // Let's check source for 1.7:
        // gpa > 1.7 (false)
        // gpa > 1.3 (true) -> "C-"
        // Let's check source for 2.0:
        // gpa > 2.0 (false)
        // gpa > 1.7 (true) -> "C"
        // Let's check source for 3.5:
        // gpa > 3.3 (true) -> "A-"
        // So for {4.0, 3.5, 1.7, 2.0, 3.0}, expected is {"A+", "A-", "C-", "C", "B"}
        double[] testGrades = {4.0, 3.5, 1.7, 2.0, 3.0};
        String[] expected = {"A+", "A-", "C-", "C", "B"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(testGrades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testBoundaryValues() {
        // Let's check boundary values against the source code:
        // 3.7: gpa > 3.7 is false -> goes to gpa > 3.3 -> "A-"
        // 2.7: gpa > 2.7 is false -> goes to gpa > 2.3 -> "B-"
        // 1.7: gpa > 1.7 is false -> goes to gpa > 1.3 -> "C-"
        // 0.7: gpa > 0.7 is false -> goes to gpa > 0.0 -> "D-"
        // 0.0: goes to else -> "E"
        double[] grades = {3.7, 2.7, 1.7, 0.7, 0.0};
        String[] expected = {"A-", "B-", "C-", "D-", "E"};
        String[] result = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, result);
    }

    @Test
    void testEdgeCases() {
        // Let's check strictly greater than boundaries:
        // 4.01: gpa == 4.0 is false, gpa > 3.7 is true -> "A"
        // 3.71: gpa > 3.7 is true -> "A"
        // 2.31: gpa > 2.3 is true -> "B-"
        // 1.01: gpa > 1.0 is true -> "D+"
        // -0.1: goes to else -> "E"
        double[] grades = {4.01, 3.71, 2.31, 1.01, -0.1};
        String[] expected = {"A", "A", "B-", "D+", "E"};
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