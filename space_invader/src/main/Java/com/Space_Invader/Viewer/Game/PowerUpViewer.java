package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.PowerUp;

public class PowerUpViewer implements ElementViewer<PowerUp> {
    @Override
    public void draw(PowerUp powerUp, Gui gui) {
        Gui.drawCharacter(powerUp.getPosition().getX(), powerUp.getPosition().getY(), 'P', "#00FF00"); // 'P' for power-up, green color
    }
}
