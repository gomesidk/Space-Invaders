package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.PowerUp;
import com.Space_Invader.Model.Game.Elements.PowerUp2;
import com.Space_Invader.Model.Position;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class PowerUp2Controller extends GameController {
    private long lastMovement;
    private long lastSpawnTime;

    public PowerUp2Controller(Space space) {
        super(space);
        this.lastMovement = 0;
        this.lastSpawnTime = 0;
    }

    // Method to spawn power-ups at random x positions at the top of the screen
    public void spawnPowerUp2() {
        Random random = new Random();
        List<PowerUp2> powerUp2 = getModel().getPowerUp2();

        int x = random.nextInt(getModel().getWidth() - 1); // Random horizontal position
        int y = 0; // Power-ups will spawn at the top (y = 0)

        powerUp2.add(new PowerUp2(x, y));
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        // Spawn new power-ups every 50 seconds (50,000 milliseconds)
        if (time - lastSpawnTime >= 50_000) {
            spawnPowerUp2();
            lastSpawnTime = time;
        }

        // Move existing power-ups every 500ms
        if (time - lastMovement > 500) {
            movePowerUp2();
            this.lastMovement = time;
        }

        handlePowerUp2Collision();
    }

    // Method to move power-ups downwards, like asteroids
    public void movePowerUp2() {
        List<PowerUp2> powerUps2 = getModel().getPowerUp2();
        for (PowerUp2 powerUp2 : powerUps2) {
            Position currentPos = powerUp2.getPosition();
            powerUp2.setPosition(new Position(currentPos.getX(), currentPos.getY() + 1));
        }

        // Remove power-ups if they fall off the screen (go below the map)
        powerUps2.removeIf(powerUp2 -> powerUp2.getPosition().getY() >= getModel().getHeight());
    }

    public void handlePowerUp2Collision() {
        List<PowerUp2> powerUps2 = getModel().getPowerUp2();
        Position spaceshipPos = getModel().getSpaceship().getPosition();

        // Check for collision between the spaceship and power-ups
        for (PowerUp2 powerUp2 : powerUps2) {
            if (powerUp2.getPosition().equals(spaceshipPos)) {
                getModel().getSpaceship().increaseScore();
                getModel().getSpaceship().increaseScore();
                getModel().removePowerUp2(powerUp2);
                break;
            }
        }
    }
}
