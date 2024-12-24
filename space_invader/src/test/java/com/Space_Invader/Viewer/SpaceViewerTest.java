package com.Space_Invader.Viewer;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.*;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Viewer.Game.GameViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;

class SpaceViewerTest {
    private Gui gui;
    private GameViewer viewer;
    private Space space;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);
        gui = Mockito.mock(Gui.class);
        viewer = new GameViewer(space);

        space.setWalls(Arrays.asList(new Wall(1, 2), new Wall(2, 3), new Wall(3, 4)));
        space.setAsteroids(Arrays.asList(new Asteroid(4, 5), new Asteroid(5, 6)));
        space.setBullets(Arrays.asList(new Bullet(4, 5), new Bullet(5, 6)));
        space.setEnemyBullets(Arrays.asList(new EnemyBullet(4, 5), new EnemyBullet(5, 6)));
        space.setFinalBosses(Arrays.asList(new FinalBoss(4, 5), new FinalBoss(5, 6)));
        space.setPowerUps(Arrays.asList(new PowerUp(4, 5), new PowerUp(5, 6)));
        space.setPowerUp2(Arrays.asList(new PowerUp2(4, 5), new PowerUp2(5, 6)));
        space.setSpaceship(new Spaceship(5, 8));
    }


    @Test
    void drawWalls() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(1, 2));
        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(2, 3));
        Mockito.verify(gui, Mockito.times(1)).drawWall(new Position(3, 4));
        Mockito.verify(gui, Mockito.times(3)).drawWall(Mockito.any(Position.class));
    }

    @Test
    void drawAsteroids() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawAsteroid(new Position(4, 5));
        Mockito.verify(gui, Mockito.times(1)).drawAsteroid(new Position(5, 6));
        Mockito.verify(gui, Mockito.times(2)).drawAsteroid(Mockito.any(Position.class));
    }

    @Test
    void drawBullets() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawBullet(new Position(4, 5));
        Mockito.verify(gui, Mockito.times(1)).drawBullet(new Position(5, 6));
        Mockito.verify(gui, Mockito.times(2)).drawBullet(Mockito.any(Position.class));
    }

    @Test
    void drawEnemyBullets() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawEnemyBullet(new Position(4, 5));
        Mockito.verify(gui, Mockito.times(1)).drawEnemyBullet(new Position(5, 6));
        Mockito.verify(gui, Mockito.times(2)).drawEnemyBullet(Mockito.any(Position.class));
    }

    @Test
    void drawPowerUp() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawPowerUp(new Position(4, 5));
        Mockito.verify(gui, Mockito.times(1)).drawPowerUp(new Position(5, 6));
        Mockito.verify(gui, Mockito.times(2)).drawPowerUp(Mockito.any(Position.class));
    }

    @Test
    void drawPowerUp2() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawPowerUp2(new Position(4, 5));
        Mockito.verify(gui, Mockito.times(1)).drawPowerUp2(new Position(5, 6));
        Mockito.verify(gui, Mockito.times(2)).drawPowerUp2(Mockito.any(Position.class));
    }

    @Test
    void drawSpaceship() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawSpaceship(new Position(5, 8));
        Mockito.verify(gui, Mockito.times(1)).drawSpaceship(Mockito.any(Position.class));
    }

   // @Test
    void drawFinalBoss() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawFinalBoss(new Position(5, 10));
        Mockito.verify(gui, Mockito.times(1)).drawFinalBoss(Mockito.any(Position.class));
    }

    @Test
    void refreshAndClear() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).clear();
        Mockito.verify(gui, Mockito.times(1)).refresh();
    }
}