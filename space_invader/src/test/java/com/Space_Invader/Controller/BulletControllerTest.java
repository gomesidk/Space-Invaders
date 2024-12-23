
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.BulletController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.*;
import com.Space_Invader.Model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BulletControllerTest {
    private BulletController controller;
    private Spaceship spaceship;
    private Space space;
    private Game game;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        spaceship = new Spaceship(5, 5);
        space.setSpaceship(spaceship);

        space.setWalls(Arrays.asList());
        space.setBullets(Arrays.asList());

        controller = new BulletController(space);

        game = Mockito.mock(Game.class);
    }

    @Test
    void moveBullets() throws IOException {
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));

        controller.step(game, Gui.ACTION.NONE, 1000);

        assertNotEquals(new Position(5, 5), bullet.getPosition());
    }



    @Test
    void moveBulletsGap() throws IOException {
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));
        space.setWalls(Arrays.asList(
                new Wall(4, 5),
                new Wall(6, 5),
                new Wall(5, 4)
        ));

        long time = 0;

        while (bullet.getPosition().equals(new Position(5, 5))) {
            time += 500;
            controller.step(game, Gui.ACTION.NONE, time);
        }

        assertEquals(new Position(5, 6), bullet.getPosition());
    }

    @Test
    void bulletCollidesWithAsteroid() throws IOException {
        // Add asteroid at (5,4)
        Asteroid asteroid = new Asteroid(5, 4);
        space.setAsteroids(Arrays.asList(asteroid));

        // Add bullet at (5,5)
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));

        // Perform step to move bullet upwards
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assertions
        assertEquals(1, spaceship.getScore(), "Spaceship's score should increase by 1 upon asteroid collision");
        assertFalse(space.getAsteroids().contains(asteroid), "Asteroid should be removed after collision");
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after collision");
    }

    @Test
    void bulletCollidesWithFinalBossDecreasesLives() throws IOException {
        // Add FinalBoss at (5,4) with 2 lives
        FinalBoss finalBoss = new FinalBoss(5, 4, 2);
        space.setFinalBosses(Arrays.asList(finalBoss));

        // Add bullet at (5,5)
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));

        // Perform step to move bullet upwards
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assertions
        assertEquals(0, spaceship.getScore(), "Spaceship's score should not increase yet");
        assertEquals(1, finalBoss.getLifes(), "FinalBoss's lives should decrease by 1");
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after collision");
        assertTrue(space.getFinalBosses().contains(finalBoss), "FinalBoss should remain as lives > 0");
    }

    @Test
    void bulletCollidesWithFinalBossRemovesItWhenLivesZero() throws IOException {
        // Add FinalBoss at (5,4) with 1 life
        FinalBoss finalBoss = new FinalBoss(5, 4, 1);
        space.setFinalBosses(Arrays.asList(finalBoss));

        // Add bullet at (5,5)
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));

        // Perform step to move bullet upwards
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assertions
        assertEquals(500, spaceship.getScore(), "Spaceship's score should increase by 500 upon FinalBoss defeat");
        assertFalse(space.getFinalBosses().contains(finalBoss), "FinalBoss should be removed after defeat");
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after collision");
    }

    @Test
    void bulletRemovedWhenReachingTopBoundary() throws IOException {
        // Initialize spaceship at y=1 (top boundary)
        spaceship = new Spaceship(5, 1, 3);
        space.setSpaceship(spaceship);

        // Add bullet at (5,1)
        Bullet bullet = new Bullet(5, 1);
        space.setBullets(Arrays.asList(bullet));

        // Perform step to move bullet upwards to (5,0)
        controller.step(game, Gui.ACTION.NONE, 500);

        // Assertions
        assertFalse(space.getBullets().contains(bullet), "Bullet should be removed after reaching the top boundary");
    }
}
