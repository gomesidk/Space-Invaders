package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.GameState;
import com.Space_Invader.States.MenuState;
import com.Space_Invader.States.PauseState;

import java.io.IOException;

public class SpaceController extends GameController {
    private final SpaceshipController spaceshipController;
    private final AsteroidController asteroidController;
    private final BulletController bulletController;
    private final PowerUpController powerupController;


    public SpaceController(Space space) {
        super(space);
        this.spaceshipController = new SpaceshipController(space);
        this.asteroidController = new AsteroidController(space);
        this.bulletController = new BulletController(space);
        this.powerupController = new PowerUpController(space);
    }

    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (action == Gui.ACTION.QUIT || getModel().getSpaceship().getLifes() == 0)
            game.setState(new MenuState(new Menu()));
        else if (action == Gui.ACTION.PAUSE) {
            // Switch to pause state
            game.setState(new PauseState((GameState) game.getState()));
        }
        else {
            spaceshipController.step(game, action, time);
            asteroidController.step(game, action, time);
            bulletController.step(game, action, time);
            powerupController.step(game, action, time);
        }
    }
}