package humaneval;

import humaneval.correct.CAR_RACE_COLLISION;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CAR_RACE_COLLISIONTest {

    @Test
    public void testCarRaceCollision() {
        CAR_RACE_COLLISION carRaceCollision = new CAR_RACE_COLLISION();

        // Normal cases
        assertEquals(4, carRaceCollision.car_race_collision(2));
        assertEquals(9, carRaceCollision.car_race_collision(3));
        assertEquals(16, carRaceCollision.car_race_collision(4));

        // Boundary values
        assertEquals(0, carRaceCollision.car_race_collision(0));
        assertEquals(1, carRaceCollision.car_race_collision(1));
        assertEquals(100, carRaceCollision.car_race_collision(10));

        // Edge cases
        assertEquals(10000, carRaceCollision.car_race_collision(100));
        assertEquals(1000000, carRaceCollision.car_race_collision(1000));

        // Negative numbers
        assertEquals(4, carRaceCollision.car_race_collision(-2));
        assertEquals(9, carRaceCollision.car_race_collision(-3));
    }
}