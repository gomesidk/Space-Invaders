package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Elements.*;
import com.Space_Invader.Model.Position;

import java.util.List;

public class Space {
    private final int width;
    private final int height;
    private final Difficulty difficulty;


    private Spaceship spaceship;

    private List<Asteroid> asteroids;
    private List<Bullet> bullets;
    private List<Wall> walls;
    private List<PowerUp> powerUps;


    public Space(int width, int height, Difficulty difficulty) {
        this.width = width;
        this.height = height;
        this.difficulty = difficulty;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Spaceship getSpaceship() {
        return spaceship;
    }

    public List<PowerUp> getPowerUps() {return powerUps; }

    public void setPowerUps(List<PowerUp> powerUps) {
        this.powerUps = powerUps;
    }

    public void setSpaceship(Spaceship spaceship) {
        this.spaceship = spaceship;
    }

    public List<Asteroid> getAsteroids() {
        return asteroids;
    }

    public void setAsteroids(List<Asteroid> asteroids) {
        this.asteroids = asteroids;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

    public void setBullets(List<Bullet> bullets) {
        this.bullets = bullets;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public boolean isEmpty(Position position) {
        for (Wall wall : walls)
            if (wall.getPosition().equals(position))
                return false;
        return true;
    }

    public void addPowerUp(PowerUp powerUp) {
        powerUps.add(powerUp);
    }

    public void removePowerUp(PowerUp powerUp) {
        powerUps.remove(powerUp);
    }

    public void removeAsteroid(Asteroid asteroid) {
        asteroids.remove(asteroid);
    }

    public void removeBullet(Bullet bullet) {
        bullets.remove(bullet);
    }



}
