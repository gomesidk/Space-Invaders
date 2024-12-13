import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class player_enemy_collision_test {
    private Space space;

    @BeforeEach
    public void setup() {
        // Initialize the Space object
        space = new Space(30, 20);
    }

    @Test
    public void testSpaceshipAsteroidCollision() {
        // Arrange: Create mocks for asteroids and set their positions to collide with the spaceship.
        Spaceship spaceship = space.getSpaceship();
        Position spaceshipPosition = spaceship.getPosition();

        List<Asteroids> mockedAsteroids = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Asteroids mockAsteroid = mock(Asteroids.class);
            // Simulate one asteroid colliding with the spaceship
            if (i == 0) {
                when(mockAsteroid.getPosition()).thenReturn(spaceshipPosition);
            } else {
                when(mockAsteroid.getPosition()).thenReturn(new Position(i, 1));
            }
            mockedAsteroids.add(mockAsteroid);
        }

        // Replace the asteroids list in Space with mocked asteroids.
        space.getAsteroids().clear();
        space.getAsteroids().addAll(mockedAsteroids);

        // Act: Trigger collision verification
        boolean collisionOccurred = space.checkCollision();

        // Assert: Verify that the collision is detected.
        assertTrue(collisionOccurred, "Collision should have been detected with the spaceship.");
    }
    @Test
    public void testGameOverCondition() {
        Space space = new Space(20, 20);
        Spaceship spaceship = space.getSpaceship();

        // Place an asteroid at the spaceship's position
        Asteroids asteroid = new Asteroids(spaceship.getPosition().getX(), spaceship.getPosition().getY());
        space.addAsteroids(asteroid);

        // Check collision
        assertTrue(space.checkCollision());
    }

}
