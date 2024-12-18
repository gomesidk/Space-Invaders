package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.FinalBoss;

public class FinalBossViewer implements ElementViewer<FinalBoss> {
    @Override
    public void draw(FinalBoss finalBoss, Gui gui) {
        gui.drawFinalBoss(finalBoss.getPosition()); // 'P' for power-up, green color
    }
}
