package humaneval;

import humaneval.correct.IS_BORED;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class IS_BOREDTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, IS_BORED.is_bored("Hello world"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(1, IS_BORED.is_bored("The sky is blue. The sun is shining. I love this weather"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(2, IS_BORED.is_bored("I am happy. You are sad? I want to go home!"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(3, IS_BORED.is_bored("I think. I wonder? I hope!"));
        }

    @Test
        public void test_gemini_5() {
            // Sentences with leading/trailing whitespaces around delimiters
            assertEquals(1, IS_BORED.is_bored("   I think so.   Not really? "));
        }

    @Test
        public void test_gemini_6() {
            assertEquals(0, IS_BORED.is_bored(""));
        }

    @Test
        void test_openai_0() {
            assertEquals(1, IS_BORED.is_bored(
                    "The sky is blue. The sun is shining. I love this weather"));
            assertEquals(3, IS_BORED.is_bored("I think. I agree! I know?"));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, IS_BORED.is_bored("Hello world"));
            assertEquals(0, IS_BORED.is_bored("It is sunny. We are happy!"));
            assertEquals(0, IS_BORED.is_bored("The word I appears later."));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, IS_BORED.is_bored("i am bored. Iam not counted."));
            assertEquals(1, IS_BORED.is_bored(" I am bored."));
            assertEquals(0, IS_BORED.is_bored("I"));
        }

    @Test
        void test_openai_3() {
            assertEquals(3, IS_BORED.is_bored("I agree. I know? I understand!"));
            assertEquals(2, IS_BORED.is_bored("I agree?!I know..."));
        }

    @Test
        void test_openai_4() {
            assertEquals(2, IS_BORED.is_bored("  I agree. \tI know!"));
            assertEquals(0, IS_BORED.is_bored(" . Iam here."));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, IS_BORED.is_bored(""));
            assertEquals(0, IS_BORED.is_bored("   \t\n  "));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> IS_BORED.is_bored(null));
        }
}
