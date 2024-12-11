package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Asteroid;
import com.Space_Invader.Model.Game.Elements.Wall;

import java.util.List;

public class Space {
    private final int width;
    private final int height;

    private Spaceship spaceship;

    private List<Asteroid> asteroids;
    private List<Wall> walls;

    public Space(int width, int height) {
        this.width = width;
        this.height = height;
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

    public void setSpaceship(Spaceship spaceship) {
        this.spaceship = spaceship;
    }

    public List<Asteroid> getAsteroids() {
        return asteroids;
    }

    public void setAsteroids(List<Asteroid> asteroids) {
        this.asteroids = asteroids;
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

    public boolean isAsteroid(Position position) {
        for (Asteroid asteroid : asteroids)
            if (asteroid.getPosition().equals(position))
                return true;
        return false;
    }
}
