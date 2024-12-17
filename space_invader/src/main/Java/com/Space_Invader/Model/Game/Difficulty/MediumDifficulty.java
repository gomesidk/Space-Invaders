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
    public int numberAsteroids() { return 7; }

    @Override
    public int getPowerUpSpawnRate() {
        return 50_000; // Spawn power-ups every 50 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 3; // Start with 3 lives
    }

    @Override
    public List<Asteroid> generateInitialAsteroids() {
        List<Asteroid> asteroids = new ArrayList<>();
        Random rand = new Random();

        // Generate moderate number of asteroids for medium difficulty
        for (int i = 0; i < 10; i++) {  // Moderate number of asteroids
            int x = rand.nextInt(100);
            int y = rand.nextInt(50);
            asteroids.add(new Asteroid(x, y));
        }

        return asteroids;
    }

    @Override
    public List<PowerUp> generateInitialPowerUps() {
        List<PowerUp> powerUps = new ArrayList<>();
        Random rand = new Random();

        // Moderate number of power-ups
        for (int i = 0; i < 3; i++) {  // Fewer power-ups than Easy
            int x = rand.nextInt(100);
            int y = rand.nextInt(50);
            powerUps.add(new PowerUp(x, y));
        }

        return powerUps;
    }

}
