import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class PositionTest {
    @Test
    public void testEquals() {
        Position pos1 = new Position(5, 10);
        Position pos2 = new Position(5, 10);
        Position pos3 = new Position(6, 10);

        assertEquals(pos1, pos2); // Should be true
        assertNotEquals(pos1, pos3); // Should be false
    }
    @Test
    public void testSettersAndGetters() {
        Position pos = new Position(0, 0);
        pos.setX(10);
        pos.setY(20);

        assertEquals(10, pos.getX());
        assertEquals(20, pos.getY());
    }
    @Test
    void testProcessKeyRight() {
        Space space = new Space(10, 10);
        Position initialPosition = space.getSpaceship().getPosition();


        KeyStroke rightKey = new KeyStroke(KeyType.ArrowRight, false, false);
        space.processKey(rightKey);

        Position newPosition = space.getSpaceship().getPosition();

        assertEquals(initialPosition.getX() + 1, newPosition.getX());
        assertEquals(initialPosition.getY(), newPosition.getY());
    }

    @Test
    void testProcessKeyLeft() {
        Space space = new Space(10, 10);
        Position initialPosition = space.getSpaceship().getPosition();


        KeyStroke leftKey = new KeyStroke(KeyType.ArrowLeft, false, false);
        space.processKey(leftKey);

        Position newPosition = space.getSpaceship().getPosition();

        assertEquals(initialPosition.getX() - 1, newPosition.getX());
        assertEquals(initialPosition.getY(), newPosition.getY());
    }

    @Test
    void testSpaceshipBoundaryRight() {
        Space space = new Space(10, 10); // A space with a 10x10 grid

        // Set spaceship near the right edge
        space.getSpaceship().setPosition(new Position(9, 5)); // At right edge

        // Simulate right arrow key
        KeyStroke rightKey = new KeyStroke(KeyType.ArrowRight, false, false);
        space.processKey(rightKey);

        Position newPosition = space.getSpaceship().getPosition();

        // Expected: Position should not exceed the right boundary
        assertEquals(9, newPosition.getX()); // X stays at the boundary
        assertEquals(5, newPosition.getY());
    }

    @Test
    void testSpaceshipBoundaryLeft() {
        Space space = new Space(10, 10); // A space with a 10x10 grid

        // Set spaceship near the right edge
        space.getSpaceship().setPosition(new Position(1, 5)); // At left edge

        // Simulate right arrow key
        KeyStroke leftKey = new KeyStroke(KeyType.ArrowLeft, false, false);
        space.processKey(leftKey);

        Position newPosition = space.getSpaceship().getPosition();

        // Expected: Position should not exceed the left boundary
        assertEquals(1, newPosition.getX()); // X stays at the boundary
        assertEquals(5, newPosition.getY());
    }
    @Test
    public void testSpaceshipBoundaryConstraints() {
        Space space = new Space(20, 20);
        Spaceship spaceship = space.getSpaceship();

        // Move spaceship to the left boundary
        spaceship.setPosition(new Position(0, 10));
        space.moveSpaceship(spaceship.moveLeft());
        assertEquals(0, spaceship.getPosition().getX()); // Should stay at boundary

        // Move spaceship to the right boundary
        spaceship.setPosition(new Position(19, 10));
        space.moveSpaceship(spaceship.moveRight());
        assertEquals(19, spaceship.getPosition().getX()); // Should stay at boundary
    }
    @Test
    public void testGameplaySequence() {
        Space space = new Space(20, 20);
        Spaceship spaceship = space.getSpaceship();

        // Step 1: Move spaceship
        Position initialPosition = spaceship.getPosition();
        space.moveSpaceship(spaceship.moveRight());
        assertEquals(initialPosition.getX() + 1, spaceship.getPosition().getX());

        // Step 2: Fire a bullet
        space.fireBullet();
        assertEquals(1, space.getBullets().size());

        // Step 3: Move bullet and check position
        Bullets bullet = space.getBullets().get(0);
        Position initialBulletPosition = bullet.getPosition();
        space.moveBullets();
        assertEquals(initialBulletPosition.getY() - 1, bullet.getPosition().getY());

        // Step 4: Simulate bullet hitting an asteroid
        Asteroids asteroid = new Asteroids(bullet.getPosition().getX(), bullet.getPosition().getY());
        space.addAsteroids(asteroid);
        int initialScore = space.getScore().getScore();
        space.verifyBulletCollisions();
        assertEquals(initialScore + 10, space.getScore().getScore());
        assertTrue(space.getAsteroids().isEmpty());
    }

    public class SpaceshipTest {

        @Test
        void testSpaceshipDraw() {
            // Mock the TextGraphics object
            TextGraphics graphics = mock(TextGraphics.class);

            // Create a Spaceship at position (5, 10)
            Spaceship spaceship = new Spaceship(5, 10);

            // Call the draw method
            spaceship.draw(graphics);

            // Verify interactions with TextGraphics
            verify(graphics).setForegroundColor(TextColor.Factory.fromString("#FFFF33"));
            verify(graphics).enableModifiers(SGR.BOLD);
            verify(graphics).putString(new TerminalPosition(5, 10), "X");
        }
    }



}





