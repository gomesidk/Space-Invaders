package com.Space_Invader.Controller;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;

import java.io.IOException;

public abstract class Controller<T> {
    private final T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(Game game, Gui.ACTION action, long time) throws IOException;
}
