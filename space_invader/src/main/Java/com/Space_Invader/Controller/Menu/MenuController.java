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
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedExit()) game.setState(null);
                if (getModel().isSelectedStart()) game.setState(new GameState(new LoaderSpaceBuilder(30, 40).createSpace()));
        }
    }
}
