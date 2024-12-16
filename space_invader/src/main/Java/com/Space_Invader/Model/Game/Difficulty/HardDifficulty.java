package com.Space_Invader.Model.Game.Difficulty;

public class HardDifficulty implements Difficulty {
    @Override
    public int getAsteroidSpawnRate() {
        return 7_000; // Spawn asteroids every 7 seconds
    }

    @Override
    public int getAsteroidSpeed() {
        return 300; // Asteroids move every 300ms
    }

    @Override
    public int getPowerUpSpawnRate() {
        return 70_000; // Spawn power-ups every 70 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 1; // Start with 1 life
    }
}