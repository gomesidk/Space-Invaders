
package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.SpaceshipController;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Game.Elements.Wall;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpaceshipControllerTest {
    private SpaceshipController controller;
    private Spaceship spaceship;
    private Space space;

    @BeforeEach
    void setUp() {
        space = new Space(10, 10, 0);

        spaceship = new Spaceship(5, 5);
        space.setSpaceship(spaceship);

        space.setWalls(Arrays.asList());
        space.setAsteroids(Arrays.asList());

        controller = new SpaceshipController(space);
    }

    @Test
    void moveHeroRightEmpty() {
        controller.moveSpaceshipRight();
        assertEquals(new Position(6, 5), spaceship.getPosition());
    }

    @Test
    void moveHeroRightNotEmpty() {
        space.setWalls(Arrays.asList(new Wall(6, 5)));
        controller.moveSpaceshipRight();
        assertEquals(new Position(5, 5), spaceship.getPosition());
    }
}
