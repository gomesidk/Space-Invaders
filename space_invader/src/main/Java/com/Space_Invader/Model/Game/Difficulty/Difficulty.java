package com.Space_Invader.Model.Game.Difficulty;

public interface Difficulty {
    int getAsteroidSpawnRate(); // Time in milliseconds
    int getAsteroidSpeed(); // Time in milliseconds for each step
    int getPowerUpSpawnRate(); // Time in milliseconds
    int getSpaceshipLifes(); // Initial number of spaceship lives
    int numberAsteroids();
    public abstract List<Asteroid> generateInitialAsteroids();
    public abstract List<PowerUp> generateInitialPowerUps();
}

