package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Asteroid;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class AsteroidController extends GameController {
    private long lastMovement;
    private long lastSpawnTime;

    public AsteroidController(Space space) {
        super(space);
        this.lastMovement = 0;
        this.lastSpawnTime = 0;
    }

    public void spawnAsteroids() {
        Random random = new Random();
        List<Asteroid> asteroids = getModel().getAsteroids();

        int numberOfAsteroidsToSpawn = 5; // Spawn 5 asteroids at a time
        for (int i = 0; i < numberOfAsteroidsToSpawn; i++) {
            int x = random.nextInt(getModel().getWidth() - 1);
            if (x == 0) x = 1;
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
