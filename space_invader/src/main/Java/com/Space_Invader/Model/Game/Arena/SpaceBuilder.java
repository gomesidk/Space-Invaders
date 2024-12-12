package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Asteroid;
import com.Space_Invader.Model.Game.Elements.Wall;

import java.util.List;

public abstract class SpaceBuilder {
    public Space createSpace() {
        Space space = new Space(getWidth(), getHeight(), getScore());

        space.setSpaceship(createSpaceship());
        space.setAsteroids(createAsteroids());
        space.setBullets(createBullets());
        space.setWalls(createWalls());

        return space;
    }

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract int getScore();


    protected abstract List<Wall> createWalls();

    protected abstract List<Asteroid> createAsteroids();

    protected abstract List<Bullet> createBullets();

    protected abstract Spaceship createSpaceship();
}
