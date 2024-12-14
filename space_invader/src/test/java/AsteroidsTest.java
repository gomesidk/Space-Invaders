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
    @Test
    public void testAsteroidSpawning() {
        Space space = new Space(20, 20);

        // Initial asteroid count
        int initialAsteroids = space.getAsteroids().size();

        // Simulate frames
        for (int i = 0; i < 30; i++) { // Asteroid spawn interval is 30
            space.spawnAsteroids();
        }

        // Check that new asteroids have been added
        assertTrue(space.getAsteroids().size() > initialAsteroids);
    }
    @Test
    public void testGameLoopMechanics() throws InterruptedException {
        Space space = new Space(20, 20);

        // Spawn an asteroid and fire a bullet
        space.addAsteroids(new Asteroids(5, 5));
        space.fireBullet();

        // Simulate game loop: Move asteroids and bullets
        space.moveAsteroids();
        space.moveBullets();

        // Verify positions
        assertEquals(6, space.getAsteroids().get(0).getPosition().getY()); // Asteroid moves down
        assertEquals(4, space.getBullets().get(0).getPosition().getY()); // Bullet moves up

        // Simulate collision
        space.verifyBulletCollisions();
        assertTrue(space.getAsteroids().isEmpty());
        assertTrue(space.getBullets().isEmpty());
    }
    public class AsteroidsTestmock {

        @Test
        void testAsteroidsDraw() {
            // Mock the TextGraphics object
            TextGraphics graphics = mock(TextGraphics.class);

            // Create an Asteroids object at position (7, 15)
            Asteroids asteroid = new Asteroids(7, 15);

            // Call the draw method
            asteroid.draw(graphics);

            // Verify interactions with TextGraphics
            verify(graphics).setBackgroundColor(TextColor.Factory.fromString("#301934  "));
            verify(graphics).setForegroundColor(TextColor.Factory.fromString("#FF3333"));
            verify(graphics).putString(new TerminalPosition(7, 15), "M");
        }
    }



}
