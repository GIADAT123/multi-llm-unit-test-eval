package humaneval;

import humaneval.correct.STRONGEST_EXTENSION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRONGEST_EXTENSIONTest {
    @Test
        public void test_gemini_0() {
            String className = "Slices";
            String[] extensions = {"SErviNGSliCes", "Cheese", "StuFfed"};
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("Slices.SErviNGSliCes", result);
        }

    @Test
        public void test_gemini_1() {
            String className = "my_class";
            String[] extensions = {"AA", "Be", "CC"};
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("my_class.AA", result);
        }

    @Test
        public void test_gemini_2() {
            // "AA" and "BB" both have strength 2. The first one should be chosen.
            String className = "Class";
            String[] extensions = {"AA", "BB", "Cc"};
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("Class.AA", result);
        }

    @Test
        public void test_gemini_3() {
            String className = "Test";
            String[] extensions = {"abc", "defg", "h"};
            // 'abc' -> CAP=0, SM=3 -> strength -3
            // 'defg' -> CAP=0, SM=4 -> strength -4
            // 'h' -> CAP=0, SM=1 -> strength -1
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("Test.h", result);
        }

    @Test
        public void test_gemini_4() {
            String className = "Test";
            String[] extensions = {"ABC", "D"};
            // 'ABC' -> CAP=3, SM=0 -> strength 3
            // 'D' -> CAP=1, SM=0 -> strength 1
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("Test.ABC", result);
        }

    @Test
        public void test_gemini_5() {
            // "aAb" -> CAP=1, SM=2 -> strength -1
            // "ABCD" -> CAP=4, SM=0 -> strength 4
            // "xyz" -> CAP=0, SM=3 -> strength -3
            String className = "MyClass";
            String[] extensions = {"aAb", "ABCD", "xyz"};
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("MyClass.ABCD", result);
        }

    @Test
        public void test_gemini_6() {
            String className = "Single";
            String[] extensions = {"OnlyOne"};
            String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
            assertEquals("Single.OnlyOne", result);
        }

    @Test
        void test_openai_0() {
            assertEquals(
                    "Slices.SErviNGSliCes",
                    STRONGEST_EXTENSION.strongest_extension(
                            "Slices",
                            new String[]{"SErviNGSliCes", "Cheese", "StuFfed"}
                    )
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    "my_class.AA",
                    STRONGEST_EXTENSION.strongest_extension(
                            "my_class",
                            new String[]{"AA", "Be", "CC"}
                    )
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    "Example.lower",
                    STRONGEST_EXTENSION.strongest_extension(
                            "Example",
                            new String[]{"lower", "mixedCase"}
                    )
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    "Type.A1!",
                    STRONGEST_EXTENSION.strongest_extension(
                            "Type",
                            new String[]{"a1!", "A1!"}
                    )
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    "Unicode.Ä",
                    STRONGEST_EXTENSION.strongest_extension(
                            "Unicode",
                            new String[]{"ä", "Ä"}
                    )
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    "Class.",
                    STRONGEST_EXTENSION.strongest_extension("Class", new String[]{""})
            );
        }

    @Test
        void test_openai_6() {
            assertEquals(
                    ".A",
                    STRONGEST_EXTENSION.strongest_extension("", new String[]{"a", "A"})
            );
        }

    @Test
        void test_openai_7() {
            assertEquals(
                    "null.A",
                    STRONGEST_EXTENSION.strongest_extension(null, new String[]{"a", "A"})
            );
        }

    @Test
        void test_openai_8() {
            assertEquals(
                    "Class.null",
                    STRONGEST_EXTENSION.strongest_extension("Class", new String[0])
            );
        }

    @Test
        void test_openai_9() {
            assertThrows(
                    NullPointerException.class,
                    () -> STRONGEST_EXTENSION.strongest_extension("Class", null)
            );
        }

    @Test
        void test_openai_10() {
            assertThrows(
                    NullPointerException.class,
                    () -> STRONGEST_EXTENSION.strongest_extension(
                            "Class",
                            new String[]{null}
                    )
            );
        }
}
