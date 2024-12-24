
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.PowerUp2Controller;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.PowerUp2;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PowerUp2ControllerTest {
    private PowerUp2Controller controller;
    private Spaceship spaceship;
    private Space space;
    private Game game;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        spaceship = new Spaceship(5, 9);
        space.setSpaceship(spaceship);

        space.setWalls(new ArrayList<>());
        space.setPowerUp2(new ArrayList<>());

        controller = new PowerUp2Controller(space);

        game = Mockito.mock(Game.class);
    }

    @Test
    void movePowerUp2() throws IOException {
        PowerUp2 powerUp2 = new PowerUp2(5, 5);
        space.setPowerUp2(Arrays.asList(powerUp2));

        controller.step(game, Gui.ACTION.NONE, 1000);

        assertNotEquals(new Position(5, 5), powerUp2.getPosition());
    }

    @Test
    void movePowerUp2Gap() throws IOException {
        PowerUp2 powerUp2 = new PowerUp2(5, 5);
        space.getPowerUp2().add(powerUp2);

        long time = 0;

        while (powerUp2.getPosition().equals(new Position(5, 5))) {
            time += 500;
            controller.step(game, Gui.ACTION.NONE, time);
        }

        assertEquals(new Position(5, 6), powerUp2.getPosition());
    }
}
