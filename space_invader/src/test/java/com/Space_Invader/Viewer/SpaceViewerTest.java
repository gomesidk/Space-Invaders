package com.Space_Invader.Viewer;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Asteroid;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Wall;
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
    void drawSpaceship() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawSpaceship(new Position(5, 8));
        Mockito.verify(gui, Mockito.times(1)).drawSpaceship(Mockito.any(Position.class));
    }

    @Test
    void refreshAndClear() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).clear();
        Mockito.verify(gui, Mockito.times(1)).refresh();
    }
}