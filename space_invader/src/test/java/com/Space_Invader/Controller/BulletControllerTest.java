
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.BulletController;
import com.Space_Invader.Game;
import com.Space_Invader.Controller.Game.AsteroidController;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Asteroid;
import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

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
    void moveBulletsClosed() throws IOException {
        Bullet bullet = new Bullet(5, 5);
        space.setBullets(Arrays.asList(bullet));
        space.setWalls(Arrays.asList(
                new Wall(4, 5),
                new Wall(6, 5),
                new Wall(5, 4),
                new Wall(5, 6)
        ));

        for (int i = 0; i < 10; i++)
            controller.step(game, Gui.ACTION.NONE, 1000);

        assertEquals(new Position(5, 5), bullet.getPosition());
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
}
