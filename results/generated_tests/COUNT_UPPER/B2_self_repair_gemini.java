package humaneval;

import humaneval.correct.COUNT_UPPER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COUNT_UPPERTest {

    @Test
    public void testExample1() {
        // 'a' (index 0 - even, lowercase)
        // 'B' (index 1 - odd)
        // 'C' (index 2 - even, uppercase consonant)
        // 'd' (index 3 - odd)
        // 'E' (index 4 - even, uppercase vowel -> count + 1)
        // 'f' (index 5 - odd)
        assertEquals(1, COUNT_UPPER.count_upper("aBCdEf"));
    }

    @Test
    public void testExample2() {
        assertEquals(0, COUNT_UPPER.count_upper("abcdefg"));
    }

    @Test
    public void testExample3() {
        // 'd' (index 0 - even)
        // 'B' (index 1 - odd)
        // 'B' (index 2 - even)
        // 'E' (index 3 - odd)
        // None of the even indices (0 and 2) contain uppercase vowels.
        assertEquals(0, COUNT_UPPER.count_upper("dBBE"));
    }

    @Test
    public void testAllUppercaseVowelsAtEvenIndices() {
        // Index 0: 'A' (Vowel) -> +1
        // Index 1: ' '
        // Index 2: 'E' (Vowel) -> +1
        // Index 3: ' '
        // Index 4: 'I' (Vowel) -> +1
        // Index 5: ' '
        // Index 6: 'O' (Vowel) -> +1
        // Index 7: ' '
        // Index 8: 'U' (Vowel) -> +1
        assertEquals(5, COUNT_UPPER.count_upper("A E I O U"));
    }

    @Test
    public void testUppercaseVowelsAtOddIndicesOnly() {
        // Index 0: 'b' (even, consonant)
        // Index 1: 'A' (odd, vowel)
        // Index 2: 'E' (even, uppercase vowel -> +1)
        assertEquals(1, COUNT_UPPER.count_upper("bAE"));
    }

    @Test
    public void testEmptyString() {
        assertEquals(0, COUNT_UPPER.count_upper(""));
    }

    @Test
    public void testSingleCharEvenIndexVowel() {
        assertEquals(1, COUNT_UPPER.count_upper("A"));
    }

    @Test
    public void testSingleCharEvenIndexConsonant() {
        assertEquals(0, COUNT_UPPER.count_upper("B"));
    }
}