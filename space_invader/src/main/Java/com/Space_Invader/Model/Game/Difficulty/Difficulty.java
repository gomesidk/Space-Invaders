package com.Space_Invader.Model.Game.Difficulty;

public interface Difficulty {
    int getAsteroidSpawnRate(); // Time in milliseconds
    int getAsteroidSpeed(); // Time in milliseconds for each step
    int getPowerUpSpawnRate(); // Time in milliseconds
    int getSpaceshipLifes(); // Initial number of spaceship lives
}

