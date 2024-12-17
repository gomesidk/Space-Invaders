package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Game.SpaceController;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Game.GameViewer;

public class GameState extends State<Space> {
    private boolean isPaused = false;

    public GameState(Space space) {
        super(space);
    }

    @Override
    protected Viewer<Space> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Space> getController() {
        return new SpaceController(getModel());
    }

    public void togglePause() {
        this.isPaused = !this.isPaused;
    }

    public boolean isPaused() {
        return isPaused;
    }
}
