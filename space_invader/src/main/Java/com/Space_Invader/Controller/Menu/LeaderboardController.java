package com.Space_Invader.Controller.Menu;

import com.Space_Invader.Game;
import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.MenuState;

import java.io.IOException;

public class LeaderboardController extends Controller<Leaderboard> {
    public LeaderboardController(Leaderboard leaderboard) {
        super(leaderboard);
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        System.out.println("LeaderboardController step()... Action: " + action);
        if (action == Gui.ACTION.SELECT || action == Gui.ACTION.QUIT) {
            System.out.println("Returning to main menu from Leaderboard...");
            game.setState(new MenuState(new Menu()));
        }
    }
}
