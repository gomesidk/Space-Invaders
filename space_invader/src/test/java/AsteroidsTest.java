import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AsteroidsTest {

    @Test
    public void testAsteroidsMoveDown() {
        // Arrange: Initialize the Space object and get initial positions of asteroids.
        Space space = new Space(30, 20);
        List<Asteroids> initialAsteroids = space.getAsteroids();

        // Store the initial positions of the asteroids.
        List<Position> initialPositions = initialAsteroids.stream()
                .map(Asteroids::getPosition)
                .toList();

        // Act: Move the asteroids one step.
        space.moveAsteroids();

        // Assert: Verify that each asteroid moved one step down.
        for (int i = 0; i < initialAsteroids.size(); i++) {
            Position initialPosition = initialPositions.get(i);
            Position newPosition = space.getAsteroids().get(i).getPosition();

            assertEquals(initialPosition.getX(), newPosition.getX(),
                    "The X position of the asteroid should not change.");
            assertEquals(initialPosition.getY() + 1, newPosition.getY(),
                    "The Y position of the asteroid should increase by 1.");
        }
    }
}
