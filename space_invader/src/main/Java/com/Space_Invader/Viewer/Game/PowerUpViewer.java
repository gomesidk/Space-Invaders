package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.PowerUp;

public class PowerUpViewer implements ElementViewer<PowerUp> {
    @Override
    public void draw(PowerUp powerUp, Gui gui) {
        gui.drawPowerUp(powerUp.getPosition()); // 'P' for power-up, green color
    }
}
