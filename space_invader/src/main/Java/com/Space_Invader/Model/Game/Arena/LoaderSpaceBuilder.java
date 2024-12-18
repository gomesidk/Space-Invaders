package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Elements.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LoaderSpaceBuilder extends SpaceBuilder {
    private final int width;
    private final int height;
    private final int score;
    private final Random random;

    public LoaderSpaceBuilder(int width, int height) {
        this.width = width;
        this.height = height;
        this.random = new Random();
        this.score = 0;
    }



    @Override
    protected int getWidth() {
        return width;
    }

    @Override
    protected int getHeight() {
        return height;
    }

    @Override
    protected int getScore() { return score; }

    @Override
    protected List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();

        // Create walls around the edges of the arena
        for (int x = 0; x < width; x++) {
            walls.add(new Wall(x, 0)); // Top wall
            walls.add(new Wall(x, height - 1)); // Bottom wall
        }
        for (int y = 0; y < height; y++) {
            walls.add(new Wall(0, y)); // Left wall
            walls.add(new Wall(width - 1, y)); // Right wall
        }

        return walls;
    }

    @Override
    protected List<Asteroid> createAsteroids() {
        return new ArrayList<>();
    }


    @Override
    protected List<Bullet> createBullets() {
        return new ArrayList<>();
    }

    @Override
    protected List<EnemyBullet> createEnemyBullets() {
        return new ArrayList<>();
    }

    @Override
    protected Spaceship createSpaceship() {
        return new Spaceship(width / 2, height - 2);
    }

    @Override
    protected List<PowerUp> createPowerUps() {
        return new ArrayList<>();
    }

    @Override
    protected List<PowerUp2> createPowerUp2() {
        return new ArrayList<>();
    }

    @Override
    protected List<FinalBoss> createFinalBoss() {
        return new ArrayList<>();
    }


    public Random getRandom() {
        return random;
    }
}