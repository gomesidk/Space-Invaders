package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Difficulty.Difficulty;
import com.Space_Invader.Model.Game.Difficulty.EasyDifficulty;
import com.Space_Invader.Model.Game.Difficulty.HardDifficulty;
import com.Space_Invader.Model.Game.Difficulty.MediumDifficulty;
import com.Space_Invader.Model.Game.Elements.PowerUp;
import com.Space_Invader.Model.Position;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class PowerUpController extends GameController {
    private long lastMovement;
    private long lastSpawnTime;

    public PowerUpController(Space space, Difficulty difficulty) {
        super(space);
        this.lastMovement = 0;
        this.lastSpawnTime = difficulty.getPowerUpSpawnRate();
    }

    // Method to spawn power-ups at random x positions at the top of the screen
    public void spawnPowerUp() {
        Random random = new Random();
        List<PowerUp> powerUps = getModel().getPowerUps();

        int x = random.nextInt(getModel().getWidth() - 1); // Random horizontal position
        int y = 0; // Power-ups will spawn at the top (y = 0)

        powerUps.add(new PowerUp(x, y));
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        // Spawn new power-ups every 50 seconds (50,000 milliseconds)
        if (time - lastSpawnTime >= 50_000) {
            spawnPowerUp();
            lastSpawnTime = time;
        }

        // Move existing power-ups every 500ms
        if (time - lastMovement > 500) {
            movePowerUps();
            this.lastMovement = time;
        }

        handlePowerUpCollision();
    }

    // Method to move power-ups downwards, like asteroids
    public void movePowerUps() {
        List<PowerUp> powerUps = getModel().getPowerUps();
        for (PowerUp powerUp : powerUps) {
            Position currentPos = powerUp.getPosition();
            powerUp.setPosition(new Position(currentPos.getX(), currentPos.getY() + 1));
        }

        // Remove power-ups if they fall off the screen (go below the map)
        powerUps.removeIf(powerUp -> powerUp.getPosition().getY() >= getModel().getHeight());
    }

    // Method to handle the collision of power-ups with the spaceship
    public void handlePowerUpCollision() {
        List<PowerUp> powerUps = getModel().getPowerUps();
        Position spaceshipPos = getModel().getSpaceship().getPosition();

        // Check for collision between the spaceship and power-ups
        for (PowerUp powerUp : powerUps) {
            if (powerUp.getPosition().equals(spaceshipPos)) {
                // The spaceship collects the power-up, gaining an extra life
                getModel().getSpaceship().increaseLifes();
                getModel().removePowerUp(powerUp); // Remove the collected power-up
                break; // Exit the loop as only one power-up can be collected at a time
            }
        }
    }
}
