package humaneval;

import humaneval.correct.GENERATE_INTEGERS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class GENERATE_INTEGERSTest {

    @Test
    void returnsEvenDigitsWithinRangeInAscendingOrder() {
        assertEquals(Arrays.asList(2, 4, 6, 8),
                GENERATE_INTEGERS.generate_integers(2, 8));
    }

    @Test
    void handlesReversedBounds() {
        assertEquals(Arrays.asList(2, 4, 6, 8),
                GENERATE_INTEGERS.generate_integers(8, 2));
    }

    @Test
    void returnsEmptyWhenRangeContainsNoEvenDigitsInSupportedRange() {
        assertEquals(Collections.emptyList(),
                GENERATE_INTEGERS.generate_integers(10, 14));
        assertEquals(Collections.emptyList(),
                GENERATE_INTEGERS.generate_integers(3, 3));
    }

    @Test
    void includesSupportedBoundaryValuesWhenInRange() {
        assertEquals(Arrays.asList(2), GENERATE_INTEGERS.generate_integers(1, 2));
        assertEquals(Arrays.asList(8), GENERATE_INTEGERS.generate_integers(8, 9));
        assertEquals(Arrays.asList(2, 4, 6, 8),
                GENERATE_INTEGERS.generate_integers(0, 10));
    }

    @Test
    void handlesNegativeBoundsAccordingToRangeClamping() {
        assertEquals(Collections.emptyList(),
                GENERATE_INTEGERS.generate_integers(-5, 1));
        assertEquals(Arrays.asList(2, 4, 6, 8),
                GENERATE_INTEGERS.generate_integers(-5, 12));
        assertEquals(Arrays.asList(2, 4),
                GENERATE_INTEGERS.generate_integers(-5, 4));
    }

    @Test
    void resultIsAnArrayList() {
        ArrayList<Integer> result = GENERATE_INTEGERS.generate_integers(2, 4);
        assertEquals(Arrays.asList(2, 4), result);
        assertNotNull(result);
    }
}