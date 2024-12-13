package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Asteroid;
import com.Space_Invader.Model.Game.Elements.Bullet;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;

import java.util.List;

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
            for (Asteroid asteroid : getModel().getAsteroids()) {
                if (asteroid.getPosition().equals(position)) {
                    getModel().getSpaceship().decreaseLifes();
                    break;
                }
            }
        }
    }

    public void ShootBullets() {
        List<Bullet> bullets = getModel().getBullets();

        int numberOfBulletsToSpawn = 1;
        for (int i = 0; i < numberOfBulletsToSpawn; i++) {
            int x = getModel().getSpaceship().getPosition().getX();
            int y = getModel().getSpaceship().getPosition().getY() - 1;
            bullets.add(new Bullet(x, y));
        }
    }

    @Override
    public void step(Game game, Gui.ACTION action, long time) {
        if (action == Gui.ACTION.RIGHT) moveSpaceshipRight();
        if (action == Gui.ACTION.LEFT) moveSpaceshipLeft();
        if (action == Gui.ACTION.SHOOT) ShootBullets();
    }
}
