package humaneval;

import humaneval.correct.LONGEST;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LONGESTTest {

    @Test
    public void testNormalCase() {
        List<String> input = Arrays.asList("a", "b", "c", "three", "four");
        String result = LONGEST.longest(input);
        assertEquals("three", result);
    }

    @Test
    public void testFirstLongestReturnedWhenTiesExist() {
        List<String> input = Arrays.asList("hello", "world", "java", "code");
        // "hello" and "world" both have length 5. The first one should be returned.
        String result = LONGEST.longest(input);
        assertEquals("hello", result);
    }

    @Test
    public void testSingleElementList() {
        List<String> input = Collections.singletonList("onlyone");
        String result = LONGEST.longest(input);
        assertEquals("onlyone", result);
    }

    @Test
    public void testEmptyList() {
        List<String> input = Collections.emptyList();
        String result = LONGEST.longest(input);
        assertNull(result);
    }

    @Test
    public void testListWithEmptyStrings() {
        List<String> input = Arrays.asList("", "a", "");
        String result = LONGEST.longest(input);
        assertEquals("a", result);
    }

    @Test
    public void testAllEmptyStrings() {
        List<String> input = Arrays.asList("", "", "");
        String result = LONGEST.longest(input);
        assertEquals("", result);
    }
}