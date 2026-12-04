package humaneval;

import humaneval.correct.NUMERICAL_LETTER_GRADE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NUMERICAL_LETTER_GRADETest {

    @Test
    public void testProvidedExample() {
        double[] grades = {4.0, 3.0, 1.7, 2.0, 3.5};
        String[] expected = {"A+", "B", "C-", "C", "A-"};
        String[] actual = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testExactBoundariesAndGrades() {
        // Testing all exact threshold points and boundaries defined in the table
        double[] grades = {
            4.0,  // A+
            3.8,  // > 3.7 -> A
            3.7,  // > 3.3 -> A- (Wait, 3.7 > 3.3 is true, but let's test specific values)
            3.4,  // > 3.3 -> A-
            3.3,  // > 3.0 -> B+
            3.1,  // > 3.0 -> B+
            3.0,  // > 2.7 -> B
            2.8,  // > 2.7 -> B
            2.7,  // > 2.3 -> B-
            2.4,  // > 2.3 -> B-
            2.3,  // > 2.0 -> C+
            2.1,  // > 2.0 -> C+
            2.0,  // > 1.7 -> C
            1.8,  // > 1.7 -> C
            1.7,  // > 1.3 -> C-
            1.4,  // > 1.3 -> C-
            1.3,  // > 1.0 -> D+
            1.1,  // > 1.0 -> D+
            1.0,  // > 0.7 -> D
            0.8,  // > 0.7 -> D
            0.7,  // > 0.0 -> D-
            0.1,  // > 0.0 -> D-
            0.0,  // 0.0 -> E
           -0.5   // < 0.0 -> E
        };

        String[] expected = {
            "A+",
            "A",
            "A-",
            "A-",
            "B+",
            "B+",
            "B",
            "B",
            "B-",
            "B-",
            "C+",
            "C+",
            "C",
            "C",
            "C-",
            "C-",
            "D+",
            "D+",
            "D",
            "D",
            "D-",
            "D-",
            "E",
            "E"
        };

        String[] actual = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testEmptyArray() {
        double[] grades = {};
        String[] expected = {};
        String[] actual = NUMERICAL_LETTER_GRADE.numerical_letter_grade(grades);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSingleElementArrays() {
        assertEquals("A+", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{4.0})[0]);
        assertEquals("A", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{3.8})[0]);
        assertEquals("E", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{0.0})[0]);
        assertEquals("E", NUMERICAL_LETTER_GRADE.numerical_letter_grade(new double[]{-1.0})[0]);
    }
}