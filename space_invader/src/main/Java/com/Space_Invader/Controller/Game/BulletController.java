package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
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

public class BulletController extends GameController {
    private long lastMovement;

    public BulletController(Space space) {
        super(space);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            moveBullets();
            this.lastMovement = time;
        }
    }

    private void moveBullets() {
        Iterator<Bullet> bulletIterator = getModel().getBullets().iterator();

        while (bulletIterator.hasNext()) {
            Bullet currentBullet = bulletIterator.next();
            Position newPosition = currentBullet.getPosition().getUp(); // Move bullet upward

            boolean bulletRemoved = false;

            // Check for collision with asteroids
            for (Asteroid asteroid : getModel().getAsteroids()) {
                if (asteroid.getPosition().equals(newPosition)) {
                    getModel().removeAsteroid(asteroid); // Remove asteroid on collision
                    getModel().getSpaceship().increaseScore();
                    bulletIterator.remove(); // Safely remove the bullet
                    bulletRemoved = true;
                    break; // Exit the loop once the collision is handled
                }
            }

            for (FinalBoss finalBoss : getModel().getFinalBosses()) {
                if (finalBoss.getPosition().equals(newPosition)) {
                    finalBoss.decreaseLifes();
                    if (finalBoss.getLifes() == 0) {
                        getModel().removeFinalBoss(finalBoss);
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                    }
                    bulletIterator.remove(); // Safely remove the bullet
                    bulletRemoved = true;
                    break; // Exit the loop once the collision is handled
                }
            }

            if (bulletRemoved) continue; // Skip further processing for this bullet if it was removed

            // Update bullet position if it didn't collide
            if (getModel().isEmpty(newPosition)) {
                currentBullet.setPosition(newPosition);
            }

            // Remove bullet if it moves out of bounds
            if (currentBullet.getPosition().getY() == 1) {
                bulletIterator.remove();
            }
        }
    }




}
