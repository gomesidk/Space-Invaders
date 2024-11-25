import org.junit.jupiter.api.Test;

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
}
