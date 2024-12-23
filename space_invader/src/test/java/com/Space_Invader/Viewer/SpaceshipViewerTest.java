
package com.Space_Invader.Viewer;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Viewer.Game.SpaceshipViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class SpaceshipViewerTest {
    private Spaceship spaceship;
    private SpaceshipViewer viewer;
    private Gui gui;

    @BeforeEach
    void setUp() {
        spaceship = new Spaceship(10, 10);
        viewer = new SpaceshipViewer();
        gui = Mockito.mock(Gui.class);
    }

    @Test
    void drawElement() {
        viewer.draw(spaceship, gui);
        Mockito.verify(gui, Mockito.times(1)).drawSpaceship(spaceship.getPosition());
    }
}
