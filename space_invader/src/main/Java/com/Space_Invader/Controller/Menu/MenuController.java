package com.Space_Invader.Controller.Menu;

import com.Space_Invader.Game;
import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.LoaderSpaceBuilder;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.GameState;

import java.io.IOException;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry(); // Navigate up in the menu
                break;
            case DOWN:
                getModel().nextEntry(); // Navigate down in the menu
                break;
            case SELECT:
                if (getModel().isSelectedExit()) {
                    game.setState(null); // Exit the game
                } else if (getModel().isSelectedStart()) {
                    String selectedDifficulty = getModel().getSelectedDifficulty();
                    System.out.println("Starting game with difficulty: " + selectedDifficulty);
                    game.setState(new GameState(new LoaderSpaceBuilder(30, 40).createSpace(), selectedDifficulty));
                }
                break;
            case RIGHT:
            case LEFT:
                getModel().cycleDifficulty(); // Add this method in Menu to cycle through difficulties
                break;
        }
    }
}
