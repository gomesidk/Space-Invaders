package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Game.PauseController;
import com.Space_Invader.Controller.Game.SpaceController;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Game.GameViewer;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.GameState;

public class PauseState extends State<Space> {

    private final GameState previousState;

    public PauseState(GameState previousState) {
        super(previousState.getModel());
        this.previousState = previousState;  // Save the previous game state to resume later
    }

    @Override
    protected Viewer<Space> getViewer() {
        return new GameViewer(getModel());  // Can display a paused view or overlay
    }

    @Override
    protected Controller<Space> getController() {
        // Use a controller that listens for user input in the pause menu
        return new PauseController(getModel(), previousState);
    }
}
