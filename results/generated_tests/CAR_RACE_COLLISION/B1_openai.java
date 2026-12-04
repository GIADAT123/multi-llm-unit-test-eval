package humaneval;

import humaneval.correct.CAR_RACE_COLLISION;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CAR_RACE_COLLISIONTest {

    @Test
    void zeroCarsProduceNoCollisions() {
        assertEquals(0, CAR_RACE_COLLISION.car_race_collision(0));
    }

    @Test
    void oneCarInEachDirectionProducesOneCollision() {
        assertEquals(1, CAR_RACE_COLLISION.car_race_collision(1));
    }

    @Test
    void normalInputsReturnTheSquareOfTheNumberOfCars() {
        assertEquals(4, CAR_RACE_COLLISION.car_race_collision(2));
        assertEquals(9, CAR_RACE_COLLISION.car_race_collision(3));
        assertEquals(25, CAR_RACE_COLLISION.car_race_collision(5));
        assertEquals(100, CAR_RACE_COLLISION.car_race_collision(10));
    }

    @Test
    void largerInputReturnsTheSquare() {
        assertEquals(1_000_000, CAR_RACE_COLLISION.car_race_collision(1_000));
    }

    @Test
    void negativeCarCountsAreOutsideTheSpecification() {
        // The specification describes n cars, so negative values are not valid inputs.
        // No behavior is asserted for them.
    }
}