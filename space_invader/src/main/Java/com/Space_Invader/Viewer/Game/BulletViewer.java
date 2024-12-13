package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Bullet;

public class BulletViewer implements ElementViewer<Bullet> {
    @Override
    public void draw(Bullet bullet, Gui gui) {
        gui.drawBullet(bullet.getPosition());
    }
}
