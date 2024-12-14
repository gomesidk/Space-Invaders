import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

import static org.junit.jupiter.api.Assertions.*;

public class BulletTest {

    @Test
    public void testBulletPosition() {
        // Arrange: Initialize the Space object and get the spaceship's current position.
        Space space = new Space(30, 20);
        Position spaceshipPosition = space.getSpaceship().getPosition();

        // Act: Fire a bullet from the spaceship.
        space.fireBullet();

        // Assert: Verify the bullet is added to the bullets list and is in the correct position.
        assertEquals(1, space.getBullets().size(), "A bullet should have been added to the bullets list.");

        // Retrieve the fired bullet.
        Bullets bullet = space.getBullets().get(0);

        // Verify the bullet's position relative to the spaceship.
        assertEquals(spaceshipPosition.getX(), bullet.getPosition().getX(),
                "The bullet's X position should match the spaceship's X position.");
        assertEquals(spaceshipPosition.getY() - 1, bullet.getPosition().getY(),
                "The bullet's Y position should be one unit above the spaceship.");
    }
    @Test
    public void testNoBulletsLeft() {
        Space space = new Space(20, 20);

        // Ensure no bullets are in play
        assertTrue(space.getBullets().isEmpty());

        // Attempt to process bullet movement
        space.moveBullets();
        assertTrue(space.getBullets().isEmpty()); // Nothing should change
    }

    @Test
    public void testMaximumAsteroids() {
        Space space = new Space(20, 20);

        // Simulate maximum asteroids on screen
        for (int i = 0; i < 100; i++) {
            space.addAsteroids(new Asteroids(i % 20, i / 20));
        }

        // Verify they were added and fit within bounds
        assertEquals(100, space.getAsteroids().size());
        for (Asteroids asteroid : space.getAsteroids()) {
            assertTrue(asteroid.getPosition().getX() < 20);
            assertTrue(asteroid.getPosition().getY() < 20);
        }
    }

    @Test
    public void testBoundaryCollisions() {
        Space space = new Space(20, 20);

        // Test spaceship boundary collision
        space.getSpaceship().setPosition(new Position(0, 10));
        space.moveSpaceship(space.getSpaceship().moveLeft());
        assertEquals(0, space.getSpaceship().getPosition().getX()); // Shouldn't move left
    }

    public class BulletsTest {

        @Test
        void testBulletsDraw() {
            // Mock the TextGraphics object
            TextGraphics graphics = mock(TextGraphics.class);

            // Create a Bullets object at position (10, 20)
            Bullets bullet = new Bullets(10, 20);

            // Call the draw method
            bullet.draw(graphics);

            // Verify interactions with TextGraphics
            verify(graphics).setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
            verify(graphics).putString(new TerminalPosition(10, 20), "|");
        }
    }


}public class SpaceTest {

    @Test
    public void testFireBullet() {
        Space space = new Space(20, 20);
        space.fireBullet();

        assertEquals(1, space.getBullets().size());
        Bullets bullet = space.getBullets().get(0);
        assertEquals(space.getSpaceship().getPosition().getX(), bullet.getPosition().getX());
        assertEquals(space.getSpaceship().getPosition().getY() - 1, bullet.getPosition().getY());
    }

    @Test
    public void testAsteroidCollision() {
        Space space = new Space(20, 20);
        Asteroids asteroid = new Asteroids(5, 10);
        space.addAsteroids(asteroid);

        Spaceship spaceship = space.getSpaceship();
        spaceship.setPosition(new Position(5, 10)); // Colliding position

        assertTrue(space.checkCollision());
    }
    @Test
    public void testStressConditions() {
        Space space = new Space(50, 50);

        // Add 100 bullets and 100 asteroids
        for (int i = 0; i < 100; i++) {
            space.addBullets(new Bullets(i % 50, 49 - i / 50));
            space.addAsteroids(new Asteroids(i % 50, i / 50));
        }

        // Simulate a few game updates
        for (int frame = 0; frame < 50; frame++) {
            space.moveBullets();
            space.moveAsteroids();
            space.verifyBulletCollisions();
        }

        // Verify that bullets were removed after moving off-screen or collisions
        assertTrue(space.getBullets().isEmpty());
        assertTrue(space.getAsteroids().size() < 100); // Some asteroids should be removed
    }
    public class SpaceTest {

        @Test
        void testSpaceDraw() {
            // Mock the TextGraphics object
            TextGraphics graphics = mock(TextGraphics.class);

            // Create a Space object
            Space space = new Space(20, 15);

            // Call the draw method
            space.draw(graphics);

            // Verify that the spaceship, walls, asteroids, and bullets were drawn
            verify(graphics, atLeastOnce()).fillRectangle(any(), any(), eq(' '));
            verify(graphics, atLeastOnce()).setBackgroundColor(any());
            verify(graphics, atLeastOnce()).putString(any(TerminalPosition.class), anyString());
        }
    }


    public class WallTest {

        @Test
        void testWallDraw() {
            // Mock the TextGraphics object
            TextGraphics graphics = mock(TextGraphics.class);

            // Create a Wall object at position (0, 0)
            Wall wall = new Wall(0, 0);

            // Call the draw method
            wall.draw(graphics);

            // Verify interactions with TextGraphics
            verify(graphics).setBackgroundColor(TextColor.Factory.fromString("#301934"));
            verify(graphics).putString(new TerminalPosition(0, 0), " ");
        }
    }


}

