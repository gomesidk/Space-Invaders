package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.EnemyBullet;
import com.Space_Invader.Model.Game.Elements.FinalBoss;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Game.Elements.Asteroid;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class EnemyBulletController extends GameController {
    private long lastMovement;

    public EnemyBulletController(Space space) {
        super(space);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            moveEnemyBullets();
            this.lastMovement = time;
        }
    }

    private void moveEnemyBullets() {
        Iterator<EnemyBullet> enemyBulletIterator = getModel().getEnemyBullets().iterator();

        while (enemyBulletIterator.hasNext()) {
            EnemyBullet currentenemyBullet = enemyBulletIterator.next();
            Position newPosition = currentenemyBullet.getPosition().getDown(); // Move bullet upward

            boolean bulletRemoved = false;

            if (currentenemyBullet.getPosition().equals(getModel().getSpaceship().getPosition())) {
                getModel().getSpaceship().decreaseLifes();
                enemyBulletIterator.remove();
                bulletRemoved = true;
                break;
            }

            if (bulletRemoved) continue; // Skip further processing for this bullet if it was removed

            // Update bullet position if it didn't collide
            if (getModel().isEmpty(newPosition)) {
                currentenemyBullet.setPosition(newPosition);
            }

            // Remove bullet if it moves out of bounds
            if (currentenemyBullet.getPosition().getY() == getModel().getHeight() - 1) {
                enemyBulletIterator.remove();
            }
        }
    }




}
