import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.util.ArrayList;
import java.util.List;

public class Space {
    private final Spaceship spaceship;

    private int width;
    private int height;

    private List<Wall> walls;

    public Spaceship getSpaceship() {
        return spaceship;
    }

    public Space(int width, int height) {
        this.width = width;
        this.height = height;

        spaceship = new Spaceship(width / 2, height / 2);
        this.walls = createWalls();
    }



    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        for (int c = 0; c < width; c++) {
            walls.add(new Wall(c, 0));
            walls.add(new Wall(c, height - 1));
        }

        for (int r = 1; r < height - 1; r++) {
            walls.add(new Wall(0, r));
            walls.add(new Wall(width - 1, r));
        }

        return walls;
    }

    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#01579B"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');

        spaceship.draw(graphics);

        for (Wall wall : walls) wall.draw(graphics);


    }

    public void processKey(KeyStroke key) {
        if (key.getKeyType() == KeyType.ArrowRight) moveSpaceship(spaceship.moveRight());
        if (key.getKeyType() == KeyType.ArrowLeft) moveSpaceship(spaceship.moveLeft());


    }




    public void moveSpaceship(Position position) {
        if (canSpaceshipMove(position)) {
            spaceship.setPosition(position);
        }
    }

    private boolean canSpaceshipMove(Position position) {
        if (position.getX() < 0) return false;
        if (position.getX() > width - 1) return false;

        for (Wall wall : walls)
            if (wall.getPosition().equals(position)) return false;

        return true;
    }
}