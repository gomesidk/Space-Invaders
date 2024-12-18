package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Game.Elements.EnemyBullet;

public class EnemyBulletsViewer implements ElementViewer<EnemyBullet> {
    @Override
    public void draw(EnemyBullet enemyBullet, Gui gui) {
        gui.drawEnemyBullet(enemyBullet.getPosition());
    }
}
