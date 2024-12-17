package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Game.SpaceController;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Difficulty.DifficultyFactory;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Game.GameViewer;

public class GameState extends State<Space> {
    private final Difficulty difficulty;

    public GameState(Space space, String selectedDifficulty) {
        super(space);
        System.out.println("Difficulty before passing to GameState: " + selectedDifficulty);
        if (selectedDifficulty == null || selectedDifficulty.isEmpty()) {
            throw new IllegalArgumentException("selectedDifficulty cannot be null or empty.");
        }
        System.out.println("Initializing GameState with Difficulty: " + selectedDifficulty);
        this.difficulty = DifficultyFactory.createDifficulty(selectedDifficulty.trim());
        if (this.difficulty == null) {
            throw new IllegalStateException("Difficulty could not be created for level: " + selectedDifficulty);
        }
        System.out.println("GameState initialized with Difficulty: " + this.difficulty);
    }

    @Override
    protected Viewer<Space> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Space> getController() {
        System.out.println("Initializing GameState with Difficulty: " + difficulty);
        return new SpaceController(getModel(), difficulty);
    }
}
