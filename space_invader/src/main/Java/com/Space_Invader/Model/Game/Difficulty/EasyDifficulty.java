package com.Space_Invader.Model.Game.Difficulty;

public class EasyDifficulty implements Difficulty {
    @Override
    public int getAsteroidSpawnRate() {
        return 15_000; // Spawn asteroids every 15 seconds
    }

    @Override
    public int getAsteroidSpeed() {
        return 2000; // Asteroids move every 800ms
    }

    @Override
    public int numberAsteroids() { return 5; }

    @Override
    public int getPowerUpSpawnRate() {
        return 30_000; // Spawn power-ups every 30 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 5; // Start with 5 lives
    }

    @Override
    public List<Asteroid> generateInitialAsteroids() {
        List<Asteroid> asteroids = new ArrayList<>();
        Random rand = new Random();

        // Generate fewer asteroids for easy difficulty
        for (int i = 0; i < 5; i++) {  // Fewer asteroids
            int x = rand.nextInt(100);  // Random x position
            int y = rand.nextInt(50);   // Random y position
            asteroids.add(new Asteroid(x, y));
        }

        return asteroids;
    }

    @Override
    public List<PowerUp> generateInitialPowerUps() {
        List<PowerUp> powerUps = new ArrayList<>();
        Random rand = new Random();

        // Generate more power-ups for easy difficulty
        for (int i = 0; i < 5; i++) {  // More power-ups
            int x = rand.nextInt(100);
            int y = rand.nextInt(50);
            powerUps.add(new PowerUp(x, y));
        }

        return powerUps;
    }

}