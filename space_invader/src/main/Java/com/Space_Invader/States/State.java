package com.Space_Invader.States;

import com.Space_Invader.Game;
import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Viewer.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    private final Controller<T> controller;
    private final Viewer<T> viewer;

    public State(T model) {
        this.model = model;
        this.viewer = getViewer();
        this.controller = getController();
    }


    protected abstract Viewer<T> getViewer();

    protected abstract Controller<T> getController();

    public T getModel() {
        return model;
    }

    public void step(Game game, Gui gui, long time) throws IOException {
        Gui.ACTION action = gui.getNextAction();
        controller.step(game, action, time);
        viewer.draw(gui);
    }
}
