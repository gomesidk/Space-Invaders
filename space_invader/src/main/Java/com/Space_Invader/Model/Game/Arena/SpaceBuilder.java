package com.Space_Invader.Model.Game.Arena;

import com.Space_Invader.Model.Game.Elements.*;

import java.util.List;

public abstract class SpaceBuilder {
    public Space createSpace() {
        Space space = new Space(getWidth(), getHeight(), getScore());

        space.setSpaceship(createSpaceship());
        space.setAsteroids(createAsteroids());
        space.setBullets(createBullets());
        space.setWalls(createWalls());
        space.setPowerUps(createPowerUps());
        space.setPowerUp2(createPowerUp2());
        space.setFinalBosses(createFinalBoss());
        space.setEnemyBullets(createEnemyBullets());

        return space;
    }

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract int getScore();


    protected abstract List<Wall> createWalls();

    protected abstract List<Asteroid> createAsteroids();

    protected abstract List<Bullet> createBullets();

    protected abstract List<EnemyBullet> createEnemyBullets();

    protected abstract Spaceship createSpaceship();

    protected abstract List<PowerUp> createPowerUps();

    protected abstract List<PowerUp2> createPowerUp2();

    protected abstract List<FinalBoss> createFinalBoss();


}
