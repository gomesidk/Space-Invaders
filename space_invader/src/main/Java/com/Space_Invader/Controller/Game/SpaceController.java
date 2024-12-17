package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.MenuState;

import java.io.IOException;

public class SpaceController extends GameController {
    private final SpaceshipController spaceshipController;
    private final AsteroidController asteroidController;
    private final BulletController bulletController;
    private final PowerUpController powerupController;


    public SpaceController(Space space, Difficulty difficulty) {
        super(space);
        this.spaceshipController = new SpaceshipController(space);
        this.asteroidController = new AsteroidController(space, difficulty);
        this.bulletController = new BulletController(space);
        this.powerupController = new PowerUpController(space, difficulty);
    }

    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (action == Gui.ACTION.QUIT || getModel().getSpaceship().getLifes() == 0)
            game.setState(new MenuState(new Menu()));
        else {
            spaceshipController.step(game, action, time);
            asteroidController.step(game, action, time);
            bulletController.step(game, action, time);
            powerupController.step(game, action, time);
        }
    }
}