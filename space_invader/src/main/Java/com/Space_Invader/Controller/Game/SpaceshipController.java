package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;

public class SpaceshipController extends GameController {
    public SpaceshipController(Space space) {
        super(space);
    }

    public void moveSpaceshipLeft() {
        moveSpaceship(getModel().getSpaceship().getPosition().getLeft());
    }

    public void moveSpaceshipRight() {
        moveSpaceship(getModel().getSpaceship().getPosition().getRight());
    }

    private void moveSpaceship(Position position) {
        if (getModel().isEmpty(position)) {
            getModel().getSpaceship().setPosition(position);
            if (getModel().isAsteroid(position)) getModel().getSpaceship().decreaseEnergy();
        }
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) {
        if (action == Gui.ACTION.RIGHT) moveSpaceshipRight();
        if (action == Gui.ACTION.LEFT) moveSpaceshipLeft();
    }
}
