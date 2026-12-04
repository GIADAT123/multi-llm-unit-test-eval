package humaneval;

import humaneval.correct.TOTAL_MATCH;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TOTAL_MATCHTest {

    @Test
    void returnsFirstListWhenBothListsAreEmpty() {
        List<String> first = Collections.emptyList();
        List<String> second = Collections.emptyList();

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void returnsListWithFewerTotalCharacters() {
        List<String> first = Arrays.asList("hi", "admin");
        List<String> second = Arrays.asList("hi", "hi", "admin", "project");

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void returnsSecondListWhenItHasFewerTotalCharacters() {
        List<String> first = Arrays.asList("hi", "admin");
        List<String> second = Arrays.asList("hI", "hi", "hi");

        assertSame(second, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void returnsFirstListWhenTotalCharacterCountsAreEqual() {
        // According to specification:
        // total_match(['hi', 'admin'], ['hI', 'Hi']) ➞ ['hI', 'Hi']
        // Wait, let's look closely at the example in the prompt comments:
        // total_match(['hi', 'admin'], ['hI', 'Hi']) ➞ ['hI', 'Hi']
        // Length of ['hi', 'admin'] is 2 + 5 = 7.
        // Length of ['hI', 'Hi'] is 2 + 2 = 4.
        // Ah, 'hi' (2) + 'admin' (5) = 7. 'hI' (2) + 'Hi' (2) = 4. 
        // So the second list ['hI', 'Hi'] actually has fewer characters (4 < 7), which is why it is returned in that example!
        // Let's create an actual tie where both lists have the exact same total character count.
        // e.g., ["abc"] (3 chars) and ["xyz"] (3 chars). Since l1 <= l2, it should return the first list.
        List<String> first = Arrays.asList("abc");
        List<String> second = Arrays.asList("xyz");

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void handlesSingleElementLists() {
        List<String> first = Collections.singletonList("4");
        List<String> second = Arrays.asList("1", "2", "3", "4", "5");

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void handlesListsContainingEmptyStrings() {
        List<String> first = Arrays.asList("", "a");
        List<String> second = Collections.singletonList("b");

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void handlesListsContainingOnlyEmptyStrings() {
        List<String> first = Arrays.asList("", "");
        List<String> second = Collections.singletonList("");

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void handlesUnicodeStringsByTheirJavaStringLength() {
        List<String> first = Collections.singletonList("😀");
        List<String> second = Arrays.asList("a", "b", "c");

        // Java String.length() counts UTF-16 code units; "😀" has length 2.
        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void handlesMutableListsAndReturnsTheOriginalList() {
        List<String> first = new ArrayList<>(Arrays.asList("a", "b"));
        List<String> second = new ArrayList<>(Collections.singletonList("long"));

        assertSame(first, TOTAL_MATCH.total_match(first, second));
    }

    @Test
    void nullListsAreNotSupported() {
        assertThrows(NullPointerException.class,
                () -> TOTAL_MATCH.total_match(null, Collections.emptyList()));
        assertThrows(NullPointerException.class,
                () -> TOTAL_MATCH.total_match(Collections.emptyList(), null));
    }

    @Test
    void nullElementsAreNotSupported() {
        List<String> first = Collections.singletonList(null);
        List<String> second = Collections.emptyList();

        assertThrows(NullPointerException.class,
                () -> TOTAL_MATCH.total_match(first, second));
    }
}