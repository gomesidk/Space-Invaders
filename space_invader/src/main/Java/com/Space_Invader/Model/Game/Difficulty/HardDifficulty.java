package com.Space_Invader.Model.Game.Difficulty;

public class HardDifficulty implements Difficulty {
    @Override
    public int getAsteroidSpawnRate() {
        return 7_000; // Spawn asteroids every 7 seconds
    }

    @Override
    public int getAsteroidSpeed() {
        return 100; // Asteroids move every 300ms
    }

    @Override
    public int numberAsteroids() { return 10; }

    @Override
    public int getPowerUpSpawnRate() {
        return 70_000; // Spawn power-ups every 70 seconds
    }

    @Override
    public int getSpaceshipLifes() {
        return 1; // Start with 1 life
    }

    @Override
    public List<Asteroid> generateInitialAsteroids() {
        List<Asteroid> asteroids = new ArrayList<>();
        Random rand = new Random();

        // Generate many asteroids for hard difficulty
        for (int i = 0; i < 20; i++) {  // Many asteroids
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

        // Generate fewer power-ups for hard difficulty
        for (int i = 0; i < 1; i++) {  // Fewer power-ups
            int x = rand.nextInt(100);
            int y = rand.nextInt(50);
            powerUps.add(new PowerUp(x, y));
        }

        return powerUps;
    }

}