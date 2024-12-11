package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Asteroid;

import java.io.IOException;

public class BulletController extends GameController {
    private long lastMovement;

    public BulletController(Space space) {
        super(space);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (Bullet bullet : getModel().getBullets())
                moveBullet(bullet, bullet.getPosition().getUp());
            this.lastMovement = time;
        }
    }

    private void moveBullet(Bullet bullet, Position position) {
        if (getModel().isEmpty(position)) {
            bullet.setPosition(position);
            if (getModel().getAsteroids().getPosition().equals(position))
                getModel().getAsteroids().decreaseEnergy();
        }
    }
}
