package humaneval;

import humaneval.correct.STRONGEST_EXTENSION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STRONGEST_EXTENSIONTest {

    @Test
    public void testExample1() {
        String className = "Slices";
        String[] extensions = {"SErviNGSliCes", "Cheese", "StuFfed"};
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("Slices.SErviNGSliCes", result);
    }

    @Test
    public void testExample2() {
        String className = "my_class";
        String[] extensions = {"AA", "Be", "CC"};
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("my_class.AA", result);
    }

    @Test
    public void testTieBreakingFirstElement() {
        // "AA" and "BB" both have strength 2. The first one should be chosen.
        String className = "Class";
        String[] extensions = {"AA", "BB", "Cc"};
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("Class.AA", result);
    }

    @Test
    public void testAllLowercase() {
        String className = "Test";
        String[] extensions = {"abc", "defg", "h"};
        // 'abc' -> CAP=0, SM=3 -> strength -3
        // 'defg' -> CAP=0, SM=4 -> strength -4
        // 'h' -> CAP=0, SM=1 -> strength -1
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("Test.h", result);
    }

    @Test
    public void testAllUppercase() {
        String className = "Test";
        String[] extensions = {"ABC", "D"};
        // 'ABC' -> CAP=3, SM=0 -> strength 3
        // 'D' -> CAP=1, SM=0 -> strength 1
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("Test.ABC", result);
    }

    @Test
    public void testMixedCaseNegativeAndPositiveStrengths() {
        // "aAb" -> CAP=1, SM=2 -> strength -1
        // "ABCD" -> CAP=4, SM=0 -> strength 4
        // "xyz" -> CAP=0, SM=3 -> strength -3
        String className = "MyClass";
        String[] extensions = {"aAb", "ABCD", "xyz"};
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("MyClass.ABCD", result);
    }

    @Test
    public void testSingleExtension() {
        String className = "Single";
        String[] extensions = {"OnlyOne"};
        String result = STRONGEST_EXTENSION.strongest_extension(className, extensions);
        assertEquals("Single.OnlyOne", result);
    }
}