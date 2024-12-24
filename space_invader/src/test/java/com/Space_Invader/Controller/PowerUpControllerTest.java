
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.PowerUpController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.PowerUp;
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

class PowerUpControllerTest {
    private PowerUpController controller;
    private Spaceship spaceship;
    private Space space;
    private Game game;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        spaceship = new Spaceship(5, 9);
        space.setSpaceship(spaceship);

        space.setWalls(Arrays.asList());
        space.setPowerUps(Arrays.asList());

        controller = new PowerUpController(space);

        game = Mockito.mock(Game.class);
    }

    @Test
    void movePowerUp() throws IOException {
        PowerUp powerUp = new PowerUp(5, 5);
        space.setPowerUps(Arrays.asList(powerUp));

        controller.step(game, Gui.ACTION.NONE, 1000);

        assertNotEquals(new Position(5, 5), powerUp.getPosition());
    }

    @Test
    void movePowerUpGap() throws IOException {
        PowerUp powerUp = new PowerUp(5, 5);
        space.setPowerUps(Arrays.asList(powerUp));

        long time = 0;

        while (powerUp.getPosition().equals(new Position(5, 5))) {
            time += 500;
            controller.step(game, Gui.ACTION.NONE, time);
        }

        assertEquals(new Position(5, 6), powerUp.getPosition());
    }
}
