
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.EnemyBulletController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;

import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Game.Elements.EnemyBullet;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class EnemyBulletControllerTest {
    private EnemyBulletController controller;
    private Spaceship spaceship;
    private Space space;
    private Game game;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        spaceship = new Spaceship(5, 5, 5);
        space.setSpaceship(spaceship);

        space.setWalls(new ArrayList<>());
        space.setEnemyBullets(new ArrayList<>());

        controller = new EnemyBulletController(space);

        game = Mockito.mock(Game.class);
    }

    @Test
    void moveBullets() throws IOException {
        EnemyBullet enemyBullet = new EnemyBullet(5, 6);
        space.getEnemyBullets().add(enemyBullet);

        controller.step(game, Gui.ACTION.NONE, 1000);

        assertNotEquals(new Position(5, 6), enemyBullet.getPosition());
    }

    @Test
    void moveEnemyBulletsGap() throws IOException {
        EnemyBullet enemyBullet = new EnemyBullet(5, 6);
        space.setEnemyBullets(Arrays.asList(enemyBullet));


        long time = 0;

        while (enemyBullet.getPosition().equals(new Position(5, 6))) {
            time += 500;
            controller.step(game, Gui.ACTION.NONE, time);
        }

        assertEquals(new Position(5, 7), enemyBullet.getPosition());
    }

    //@Test
    void enemyBulletCollidesWithSpaceship_DecreasesLivesAndRemovesBullet() throws IOException {
        // Add enemy bullet at spaceship's position
        EnemyBullet enemyBullet = new EnemyBullet(5, 4);
        space.getEnemyBullets().add(enemyBullet);

        // Perform step to process collision
        controller.step(game, Gui.ACTION.NONE, 1500);

        // Assertions
        assertEquals(4, spaceship.getLifes(), "Spaceship's lives should decrease by 1 upon collision");
        assertFalse(space.getEnemyBullets().contains(enemyBullet), "Enemy bullet should be removed after collision");
    }


}
