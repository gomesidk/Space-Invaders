package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Asteroid;

public class AsteroidsViewer implements ElementViewer<Asteroid> {
    @Override
    public void draw(Asteroid asteroid, Gui gui) {
        gui.drawAsteroid(asteroid.getPosition());
    }
}
