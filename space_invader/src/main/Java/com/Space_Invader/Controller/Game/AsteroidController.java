package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Asteroid;

import java.io.IOException;

public class AsteroidController extends GameController {
    private long lastMovement;

    public AsteroidController(Space space) {
        super(space);
        this.lastMovement = 0;
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (time - lastMovement > 500) {
            for (Asteroid asteroid : getModel().getAsteroids())
                moveAsteroid(asteroid, asteroid.getPosition().getRandomNeighbour());
            this.lastMovement = time;
        }
    }

    private void moveAsteroid(Asteroid asteroid, Position position) {
        if (getModel().isEmpty(position)) {
            asteroid.setPosition(position);
            if (getModel().getSpaceship().getPosition().equals(position))
                getModel().getSpaceship().decreaseEnergy();
        }
    }
}
