import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {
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
}
