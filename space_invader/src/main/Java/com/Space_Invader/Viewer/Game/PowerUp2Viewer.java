package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.PowerUp2;

public class PowerUp2Viewer implements ElementViewer<PowerUp2> {
    @Override
    public void draw(PowerUp2 powerUp2, Gui gui) {
        gui.drawPowerUp2(powerUp2.getPosition()); // 'P' for power-up, green color
    }
}
