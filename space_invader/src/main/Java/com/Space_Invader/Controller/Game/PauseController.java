package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.GameState;
import com.Space_Invader.States.MenuState;

import java.io.IOException;

public class PauseController extends GameController {

    private final GameState previousState;

    public PauseController(Space space, GameState previousState) {
        super(space);
        this.previousState = previousState;
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (action == Gui.ACTION.PAUSE) {
            // Resume the game by returning to the previous state
            game.setState(previousState);
        } else if (action == Gui.ACTION.RESTART) {
            // Restart the game from the beginning
            game.setState(new GameState(new Space(800, 600, 0)));  // Example dimensions (800x600) and score (0)
        } else if (action == Gui.ACTION.QUIT) {
            // Exit to the main menu
            game.setState(new MenuState(new Menu()));
        }
    }
}
