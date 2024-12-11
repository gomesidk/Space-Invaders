package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Spaceship;

public class SpaceshipViewer implements ElementViewer<Spaceship> {
    @Override
    public void draw(Spaceship spaceship, Gui gui) {
        gui.drawSpaceship(spaceship.getPosition());
    }
}
