package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Menu.LeaderboardController;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Menu.LeaderboardViewer; // or implement your own viewer

public class LeaderboardState extends State<Leaderboard> {
    public LeaderboardState(Leaderboard leaderboard) {
        super(leaderboard);
        System.out.println("LeaderboardState created with model: " + leaderboard);

    }

    @Override
    protected Viewer<Leaderboard> getViewer() {
        System.out.println("LeaderboardState getViewer() called...");
        return new LeaderboardViewer(getModel());
    }

    @Override
    protected Controller<Leaderboard> getController() {
        System.out.println("LeaderboardState getController() called...");
        return new LeaderboardController(getModel());
    }
}
