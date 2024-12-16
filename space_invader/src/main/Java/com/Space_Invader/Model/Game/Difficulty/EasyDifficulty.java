package com.Space_Invader.Model.Game.Difficulty;

public class EasyDifficulty implements Difficulty {
    @Override
    public int getAsteroidSpawnRate() {
        return 15_000; // Spawn asteroids every 15 seconds
    }

    @Override
    public int getAsteroidSpeed() {
        return 800; // Asteroids move every 800ms
    }

    @Override
    public int getPowerUpSpawnRate() {
        return 30_000; // Spawn power-ups every 30 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 5; // Start with 5 lives
    }
}