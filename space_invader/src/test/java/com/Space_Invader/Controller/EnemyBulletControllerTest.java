
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.EnemyBulletController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;

import com.Space_Invader.Model.Game.Elements.EnemyBullet;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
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

        spaceship = new Spaceship(5, 5);
        space.setSpaceship(spaceship);

        space.setWalls(Arrays.asList());
        space.setEnemyBullets(Arrays.asList());

        controller = new EnemyBulletController(space);

        game = Mockito.mock(Game.class);
    }

    @Test
    void moveBullets() throws IOException {
        EnemyBullet enemyBullet = new EnemyBullet(5, 5);
        space.setEnemyBullets(Arrays.asList(enemyBullet));

        controller.step(game, Gui.ACTION.NONE, 1000);

        assertNotEquals(new Position(5, 5), enemyBullet.getPosition());
    }

    @Test
    void moveBulletsGap() throws IOException {
        EnemyBullet enemyBullet = new EnemyBullet(5, 5);
        space.setEnemyBullets(Arrays.asList(enemyBullet));
        space.setWalls(Arrays.asList(
                new Wall(4, 5),
                new Wall(6, 5),
                new Wall(5, 4)
        ));

        long time = 0;

        while (enemyBullet.getPosition().equals(new Position(5, 5))) {
            time += 500;
            controller.step(game, Gui.ACTION.NONE, time);
        }

        assertEquals(new Position(5, 6), enemyBullet.getPosition());
    }

    @Test
    void enemyBulletCollidesWithSpaceship_DecreasesLivesAndRemovesBullet() throws IOException {
        // Add enemy bullet at spaceship's position
        EnemyBullet enemyBullet = new EnemyBullet(5, 5);
        space.setEnemyBullets(Arrays.asList(enemyBullet));

        // Perform step to process collision
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assertions
        assertEquals(2, spaceship.getLifes(), "Spaceship's lives should decrease by 1 upon collision");
        assertFalse(space.getEnemyBullets().contains(enemyBullet), "Enemy bullet should be removed after collision");
    }


}
