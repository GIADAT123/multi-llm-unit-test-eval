package humaneval;

import humaneval.correct.CAR_RACE_COLLISION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CAR_RACE_COLLISIONTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, CAR_RACE_COLLISION.car_race_collision(0), 
                "Zero cars should result in zero collisions.");
        }

    @Test
        public void test_gemini_1() {
            assertEquals(1, CAR_RACE_COLLISION.car_race_collision(1), 
                "1 car from each direction should result in 1 collision (1 * 1 = 1).");
        }

    @Test
        public void test_gemini_2() {
            assertEquals(4, CAR_RACE_COLLISION.car_race_collision(2), 
                "2 cars from each direction should result in 4 collisions (2 * 2 = 4).");
            assertEquals(9, CAR_RACE_COLLISION.car_race_collision(3), 
                "3 cars from each direction should result in 9 collisions (3 * 3 = 9).");
        }

    @Test
        public void test_gemini_3() {
            assertEquals(25, CAR_RACE_COLLISION.car_race_collision(5), 
                "5 cars from each direction should result in 25 collisions (5 * 5 = 25).");
            assertEquals(100, CAR_RACE_COLLISION.car_race_collision(10), 
                "10 cars from each direction should result in 100 collisions (10 * 10 = 100).");
        }

    @Test
        public void test_gemini_4() {
            assertEquals(10000, CAR_RACE_COLLISION.car_race_collision(100), 
                "100 cars from each direction should result in 10000 collisions.");
        }

    @Test
        public void test_gemini_5() {
            // Since n represents the number of cars, mathematically n*n is positive,
            // but depending on how negative input is handled, this tests the current implementation behavior.
            assertEquals(1, CAR_RACE_COLLISION.car_race_collision(-1), 
                "Negative input -1 should return 1 based on mathematical product (-1 * -1).");
            assertEquals(4, CAR_RACE_COLLISION.car_race_collision(-2), 
                "Negative input -2 should return 4 based on mathematical product (-2 * -2).");
        }

    @Test
        void test_openai_0() {
            assertEquals(0, CAR_RACE_COLLISION.car_race_collision(0));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, CAR_RACE_COLLISION.car_race_collision(1));
        }

    @Test
        void test_openai_2() {
            assertEquals(4, CAR_RACE_COLLISION.car_race_collision(2));
            assertEquals(9, CAR_RACE_COLLISION.car_race_collision(3));
            assertEquals(25, CAR_RACE_COLLISION.car_race_collision(5));
            assertEquals(100, CAR_RACE_COLLISION.car_race_collision(10));
        }

    @Test
        void test_openai_3() {
            assertEquals(1_000_000, CAR_RACE_COLLISION.car_race_collision(1_000));
        }

    @Test
        void test_openai_4() {
            // The specification describes n cars, so negative values are not valid inputs.
            // No behavior is asserted for them.
        }

    @Test
        public void test_cohere_0() {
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
