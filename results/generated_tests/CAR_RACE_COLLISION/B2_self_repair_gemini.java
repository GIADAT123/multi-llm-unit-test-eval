package humaneval;

import humaneval.correct.CAR_RACE_COLLISION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CAR_RACE_COLLISIONTest {

    @Test
    public void testZeroCars() {
        assertEquals(0, CAR_RACE_COLLISION.car_race_collision(0), 
            "Zero cars should result in zero collisions.");
    }

    @Test
    public void testSingleCar() {
        assertEquals(1, CAR_RACE_COLLISION.car_race_collision(1), 
            "1 car from each direction should result in 1 collision (1 * 1 = 1).");
    }

    @Test
    public void testSmallNumberOFCars() {
        assertEquals(4, CAR_RACE_COLLISION.car_race_collision(2), 
            "2 cars from each direction should result in 4 collisions (2 * 2 = 4).");
        assertEquals(9, CAR_RACE_COLLISION.car_race_collision(3), 
            "3 cars from each direction should result in 9 collisions (3 * 3 = 9).");
    }

    @Test
    public void testMediumNumberOFCars() {
        assertEquals(25, CAR_RACE_COLLISION.car_race_collision(5), 
            "5 cars from each direction should result in 25 collisions (5 * 5 = 25).");
        assertEquals(100, CAR_RACE_COLLISION.car_race_collision(10), 
            "10 cars from each direction should result in 100 collisions (10 * 10 = 100).");
    }

    @Test
    public void testLargeNumberOFCars() {
        assertEquals(10000, CAR_RACE_COLLISION.car_race_collision(100), 
            "100 cars from each direction should result in 10000 collisions.");
    }

    @Test
    public void testNegativeNumberOFCars() {
        // Since n represents the number of cars, mathematically n*n is positive,
        // but depending on how negative input is handled, this tests the current implementation behavior.
        assertEquals(1, CAR_RACE_COLLISION.car_race_collision(-1), 
            "Negative input -1 should return 1 based on mathematical product (-1 * -1).");
        assertEquals(4, CAR_RACE_COLLISION.car_race_collision(-2), 
            "Negative input -2 should return 4 based on mathematical product (-2 * -2).");
    }
}