package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Elements.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LoaderSpaceBuilder extends SpaceBuilder {
    private final int width;
    private final int height;

    public LoaderSpaceBuilder(int width, int height, Difficulty difficulty) {
        super(difficulty);
        this.width = width;
        this.height = height;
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
        Difficulty difficulty = getDifficulty();
        return difficulty.generateInitialAsteroids();
    }


    @Override
    protected List<Bullet> createBullets() {
        return new ArrayList<>();
    }

    @Override
    protected Spaceship createSpaceship() {
        return new Spaceship(width / 2, height - 2);
    }

    @Override
    protected List<PowerUp> createPowerUps() {
        return getDifficulty().generateInitialPowerUps(); // Example method in Difficulty
    }

}