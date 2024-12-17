package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Difficulty.EasyDifficulty;
import com.Space_Invader.Model.Game.Difficulty.HardDifficulty;
import com.Space_Invader.Model.Game.Difficulty.MediumDifficulty;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Asteroid;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class AsteroidController extends GameController {
    private long lastMovement;
    private long lastSpawnTime;
    private final int numberasteroids;

    public AsteroidController(Space space, Difficulty difficulty) {
        super(space);
        if (difficulty == null) {
            throw new IllegalArgumentException("Difficulty cannot be null");
        }
        this.lastMovement = difficulty.getAsteroidSpeed();
        this.lastSpawnTime = difficulty.getAsteroidSpawnRate();
        this.numberasteroids = difficulty.numberAsteroids();
    }

    public void spawnAsteroids() {
        Random random = new Random();
        List<Asteroid> asteroids = getModel().getAsteroids();

        int numberOfAsteroidsToSpawn = numberasteroids; // Spawn 5 asteroids at a time
        for (int i = 0; i < numberOfAsteroidsToSpawn; i++) {
            int x = random.nextInt(getModel().getWidth() - 1); // Random horizontal position
            int y = 0; // Top of the map (y = 0)
            asteroids.add(new Asteroid(x, y));
        }
    }


    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        // Spawn new asteroids every 10 seconds
        if (time - lastSpawnTime >= 10_000) {
            spawnAsteroids();
            lastSpawnTime = time;
        }

        // Move existing asteroids every 500ms
        if (time - lastMovement > 500) {
            moveAsteroids();
            this.lastMovement = time;
        }
    }


    public void moveAsteroids() {
        List<Asteroid> asteroids = getModel().getAsteroids();
        for (Asteroid asteroid : asteroids) {
            Position currentPos = asteroid.getPosition();
            asteroid.setPosition(new Position(currentPos.getX(), currentPos.getY() + 1));
            if (asteroid.getPosition().equals(getModel().getSpaceship().getPosition())) getModel().getSpaceship().decreaseLifes();
        }
        asteroids.removeIf(asteroid -> asteroid.getPosition().getY() >= getModel().getHeight());
    }

}
