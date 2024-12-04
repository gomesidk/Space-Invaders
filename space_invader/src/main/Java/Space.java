import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Space {
    private final Spaceship spaceship;
    private int asteroidSpawnCounter = 0; // Counter to track when to spawn new asteroids
    private final int asteroidSpawnInterval = 30; // Number of frames between asteroid spawns
    private int width;
    private int height;

    private List<Wall> walls;
    private final List<Asteroids> asteroids;
    private final List<Bullets> bullets = new ArrayList<>();
    private final Score score;

    public Spaceship getSpaceship() {
        return spaceship;
    }

    // Method to get the list of asteroids.
    public List<Asteroids> getAsteroids() {
        return asteroids;
    }

    public boolean containsBullet(Bullets bullet) {
        // Check if the bullet is in the space (e.g., via a list or set)
        return bullets.contains(bullet);
    }

    public boolean containsAsteroid(Asteroids asteroid) {
        // Check if the asteroid is in the space (e.g., via a list or set)
        return asteroids.contains(asteroid);
    }

    public boolean checkCollision() {
        for (Asteroids asteroid : asteroids) {
            if (spaceship.getPosition().equals(asteroid.getPosition())) {
                return true; // Collision detected
            }
        }
        return false; // No collision
    }


    // Method to fire a bullet.
    public void fireBullet() {
        Position spaceshipPosition = spaceship.getPosition();
        bullets.add(new Bullets(spaceshipPosition.getX(), spaceshipPosition.getY() - 1));
    }

    // Method to get bullets (for testing and other purposes).
    public List<Bullets> getBullets() {
        return bullets;
    }

    public Space(int width, int height) {
        this.width = width;
        this.height = height;

        spaceship = new Spaceship(width / 2, height / 2 + 12);
        this.walls = createWalls();
        this.asteroids = createAsteroids();
        this.score = new Score();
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

    public void addBullets(Bullets bullet) {
        bullets.add(bullet);
    }

    public void addAsteroids(Asteroids asteroid) {
        asteroids.add(asteroid);
    }

    private List<Asteroids> createAsteroids() {
        Random random = new Random();
        ArrayList<Asteroids> asteroids = new ArrayList<>();
        for (int i = 0; i < 20; i++)
            asteroids.add(new Asteroids(random.nextInt(width - 2) + 1, -random.nextInt(21)));
        return asteroids;
    }

    void spawnAsteroids() {
        // Increment counter and check if it's time to spawn new asteroids
        asteroidSpawnCounter++;
        if (asteroidSpawnCounter >= asteroidSpawnInterval) {
            asteroidSpawnCounter = 0; // Reset counter
            asteroids.addAll(createAsteroids()); // Add 20 new asteroids to the list
        }
    }

    public void draw(TextGraphics graphics) {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#301934"));
        graphics.fillRectangle(new TerminalPosition(0, 0), new TerminalSize(width, height), ' ');

        spaceship.draw(graphics);

        for (Wall wall : walls) wall.draw(graphics);
        for (Asteroids asteroid : asteroids) asteroid.draw(graphics);
        for (Bullets bullet : bullets) bullet.draw(graphics);
        score.draw(graphics, 1, 1);
    }

    public void processKey(KeyStroke key) {
        if (key.getKeyType() == KeyType.ArrowRight) moveSpaceship(spaceship.moveRight());
        if (key.getKeyType() == KeyType.ArrowLeft) moveSpaceship(spaceship.moveLeft());
        if (key.getKeyType() == KeyType.Character && key.getCharacter() == ' ') addBullets(new Bullets(spaceship.getPosition().getX(), spaceship.getPosition().getY() - 1));

    }

    void verifyAsteroidCollisions() {
        for (Asteroids asteroid : asteroids)
            if (spaceship.getPosition().equals(asteroid.getPosition())) {
                System.out.println("You died!");
                System.out.println("Your score: " + score.toString());
                System.exit(0);
            }
    }

    void verifyBulletCollisions() {
        for (int i = 0; i < bullets.size(); i++) {
            Bullets bullet = bullets.get(i);

            for (int j = 0; j < asteroids.size(); j++) {
                Asteroids asteroid = asteroids.get(j);

                if (bullet.getPosition().equals(asteroid.getPosition())) {
                    bullets.remove(i--);
                    asteroids.remove(j--);
                    score.increment(10);
                    break;
                }
            }
        }
    }


    void moveAsteroids() {
        for (Asteroids asteroid : asteroids) {
            Position asteroidPosition = asteroid.move();
            asteroid.setPosition(asteroidPosition);
        }
    }

    void moveBullets() {
        for (int i = 0; i < bullets.size(); i++) {
            Bullets bullet = bullets.get(i);
            Position newPosition = bullet.moveUp();

            // Remove bullet if it goes off-screen
            if (newPosition.getY() < 0) {
                bullets.remove(i--);
            } else {
                bullet.setPosition(newPosition);
            }
        }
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