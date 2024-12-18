package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.*;
import com.Space_Invader.Model.Position;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class FinalBossController extends GameController {
    private long lastMovement;
    private long lastSpawnTime;
    private long lastshootingTime;

    public FinalBossController(Space space) {
        super(space);
        this.lastMovement = 0;
        this.lastSpawnTime = 0;
        this.lastshootingTime = 0;
    }

    // Method to spawn power-ups at random x positions at the top of the screen
    public void spawnFinalBoss() {
        Random random = new Random();
        List<FinalBoss> finalBosses = getModel().getFinalBosses();

        int x = random.nextInt(getModel().getWidth() - 1); // Random horizontal position
        int y = 0; // Power-ups will spawn at the top (y = 0)

        finalBosses.add(new FinalBoss(x, y));
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (time - lastSpawnTime >= 120_000 && getModel().getFinalBosses().isEmpty()) {
            spawnFinalBoss();
            lastSpawnTime = time;
        }
        if (time - lastMovement > 500) {
            moveFinalBoss();
            this.lastMovement = time;
        }
        if (time - lastshootingTime > 10000) {
            if (getModel().getFinalBosses().getFirst().getPosition().getY() >= getModel().getHeight() / 2) {
                FinalBossShooting();
                this.lastshootingTime = time;
            }
        }
        handleFinalBossCollision();
    }

    public void moveFinalBoss() {
        List<FinalBoss> finalBosses = getModel().getFinalBosses();
        for (FinalBoss finalBoss : finalBosses) {
            Position currentPos = finalBoss.getPosition();
            if (currentPos.getY() < getModel().getHeight() / 2) finalBoss.setPosition(new Position(currentPos.getX(), currentPos.getY() + 1));
        }
    }

    public void handleFinalBossCollision() {
        List<FinalBoss> finalBosses = getModel().getFinalBosses();
        List<Bullet> bullets = getModel().getBullets();
        for (FinalBoss finalBoss : finalBosses) {
            for (Bullet bullet : bullets) {
                if (finalBoss.getPosition() == bullet.getPosition()) {
                    finalBoss.decreaseLifes();
                    if (finalBoss.getLifes() == 0) {
                        getModel().removeFinalBoss(finalBoss);
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                        getModel().getSpaceship().increaseScore();
                    }
                }
            }
        }
    }

    public void FinalBossShooting() {
        List<EnemyBullet> enemyBullets = getModel().getEnemyBullets();

        int numberOfBulletsToSpawn = 1;
        for (int i = 0; i < numberOfBulletsToSpawn; i++) {
            int x = getModel().getFinalBosses().getFirst().getPosition().getX();
            int y = getModel().getFinalBosses().getFirst().getPosition().getY() + 1;
            enemyBullets.add(new EnemyBullet(x, y));
        }
    }
}
