package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Game.SpaceController;
import com.Space_Invader.Model.Game.Arena.LoaderSpaceBuilder;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Difficulty.EasyDifficulty;
import com.Space_Invader.Model.Game.Difficulty.HardDifficulty;
import com.Space_Invader.Model.Game.Difficulty.MediumDifficulty;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Game.GameViewer;

public class GameState extends State<Space> {
    private final Difficulty difficulty;


    public GameState(int width, int height, int selectedDifficulty) {
        super(createSpace(width, height, mapDifficulty(selectedDifficulty)));
        this.difficulty = mapDifficulty(selectedDifficulty);
        System.out.println("GameState initialized with Difficulty: " + difficulty);
    }

    private static Difficulty mapDifficulty(int selectedDifficulty) {
        switch (selectedDifficulty) {
            case 0: return new EasyDifficulty();
            case 1: return new MediumDifficulty();
            case 2: return new HardDifficulty();
            default: throw new IllegalArgumentException("Invalid difficulty level: " + selectedDifficulty);
        }
    }

    private static Space createSpace(int width, int height, Difficulty difficulty) {
        return new LoaderSpaceBuilder(width, height, difficulty).createSpace();
    }

    @Override
    protected Viewer<Space> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Space> getController() {
        return new SpaceController(getModel(), difficulty);
    }
}
