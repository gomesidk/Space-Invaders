package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Elements.*;

import java.util.List;

public abstract class SpaceBuilder {
    private final Difficulty difficulty;

    public SpaceBuilder(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    public Space createSpace() {
        Space space = new Space(getWidth(), getHeight(), getDifficulty());

        space.setSpaceship(createSpaceship());
        space.setAsteroids(createAsteroids());
        space.setBullets(createBullets());
        space.setWalls(createWalls());
        space.setPowerUps(createPowerUps());

        return space;
    }

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract List<Wall> createWalls();

    protected abstract List<Asteroid> createAsteroids();

    protected abstract List<Bullet> createBullets();

    protected abstract Spaceship createSpaceship();

    protected abstract List<PowerUp> createPowerUps();

    protected Difficulty getDifficulty() {
        return difficulty;
    }

}
