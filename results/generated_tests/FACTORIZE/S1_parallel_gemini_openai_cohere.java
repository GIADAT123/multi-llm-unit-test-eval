package humaneval;

import humaneval.correct.FACTORIZE;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FACTORIZETest {
    @Test
        public void test_gemini_0() {
            List<Integer> expected = List.of(7);
            List<Integer> actual = FACTORIZE.factorize(7);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> expected = List.of(2, 2, 2);
            List<Integer> actual = FACTORIZE.factorize(8);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> expected = List.of(2, 3);
            List<Integer> actual = FACTORIZE.factorize(6);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            // 25 = 5 * 5
            List<Integer> expected = List.of(5, 5);
            List<Integer> actual = FACTORIZE.factorize(25);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            // Based on the code: while loop doesn't run, if (n > 1) doesn't run, returns empty list.
            List<Integer> expected = List.of();
            List<Integer> actual = FACTORIZE.factorize(1);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(List.of(2), FACTORIZE.factorize(2));
            assertEquals(List.of(3), FACTORIZE.factorize(3));
            assertEquals(List.of(13), FACTORIZE.factorize(13));
        }

    @Test
        void test_openai_1() {
            assertEquals(List.of(2, 2), FACTORIZE.factorize(4));
            assertEquals(List.of(2, 3), FACTORIZE.factorize(6));
            assertEquals(List.of(2, 2, 2), FACTORIZE.factorize(8));
            assertEquals(List.of(2, 2, 3, 3), FACTORIZE.factorize(36));
            assertEquals(List.of(2, 2, 2, 3, 3, 5), FACTORIZE.factorize(360));
        }

    @Test
        void test_openai_2() {
            assertEquals(List.of(2, 2, 2, 2, 2), FACTORIZE.factorize(32));
            assertEquals(List.of(3, 3, 3, 3), FACTORIZE.factorize(81));
            assertEquals(List.of(5, 5, 5), FACTORIZE.factorize(125));
        }

    @Test
        void test_openai_3() {
            assertEquals(List.of(), FACTORIZE.factorize(1));
            assertEquals(List.of(), FACTORIZE.factorize(0));
        }

    @Test
        void test_openai_4() {
            assertEquals(List.of(), FACTORIZE.factorize(-1));
            assertEquals(List.of(), FACTORIZE.factorize(-12));
        }

    @Test
        void test_openai_5() {
            assertEquals(List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2),
                    FACTORIZE.factorize(1024));
            assertEquals(List.of(2, 3, 5, 7, 11, 13),
                    FACTORIZE.factorize(30030));
        }

    @Test
        void test_openai_6() {
            List<Integer> first = FACTORIZE.factorize(12);
            List<Integer> second = FACTORIZE.factorize(12);
    
            assertEquals(List.of(2, 2, 3), first);
            assertEquals(List.of(2, 2, 3), second);
            assertNotSame(first, second);
        }

    @Test
        public void test_cohere_0() {
            List<Integer> expected = new ArrayList<>();
            expected.add(2);
            expected.add(3);
            expected.add(5);
            assertEquals(expected, FACTORIZE.factorize(30));
        }

    @Test
        public void test_cohere_1() {
            List<Integer> expected = new ArrayList<>();
            expected.add(2);
            expected.add(3);
            expected.add(5);
            expected.add(7);
            assertEquals(expected, FACTORIZE.factorize(210));
        }

    @Test
        public void test_cohere_2() {
            List<Integer> expected = new ArrayList<>();
            expected.add(2);
            expected.add(2);
            expected.add(2);
            expected.add(2);
            expected.add(2);
            assertEquals(expected, FACTORIZE.factorize(32));
        }
}
