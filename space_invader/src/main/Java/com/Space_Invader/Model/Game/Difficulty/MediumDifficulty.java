package com.Space_Invader.Model.Game.Difficulty;

public class MediumDifficulty implements Difficulty {
    @Override
    public int getAsteroidSpawnRate() {
        return 10_000; // Spawn asteroids every 10 seconds
    }

    @Override
    public int getAsteroidSpeed() {
        return 500; // Asteroids move every 500ms
    }

    @Override
    public int getPowerUpSpawnRate() {
        return 50_000; // Spawn power-ups every 50 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 3; // Start with 3 lives
    }
}
