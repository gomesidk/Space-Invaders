package com.Space_Invader.Controller.Game;

import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.MenuState;

import java.io.IOException;

public class SpaceController extends GameController {
    private final SpaceshipController spaceshipController;
    private final AsteroidController asteroidController;
    private final BulletController bulletController;
    private final EnemyBulletController enemyBulletController;
    private final PowerUpController powerupController;
    private final PowerUp2Controller powerup2Controller;
    private final FinalBossController finalBossController;



    public SpaceController(Space space) {
        super(space);
        this.spaceshipController = new SpaceshipController(space);
        this.asteroidController = new AsteroidController(space);
        this.bulletController = new BulletController(space);
        this.enemyBulletController = new EnemyBulletController(space);
        this.powerupController = new PowerUpController(space);
        this.powerup2Controller = new PowerUp2Controller(space);
        this.finalBossController = new FinalBossController(space);
    }

    public void step(Game game, Gui.ACTION action, long time) throws IOException {
        if (action == Gui.ACTION.QUIT || getModel().getSpaceship().getLifes() == 0) {
            int finalScore = getModel().getSpaceship().getScore();
            String playerName = Game.getNextPlayerName();
            Game.leaderboard.addScore(playerName, finalScore);
            game.setState(new MenuState(new Menu()));
        }

        else {
            spaceshipController.step(game, action, time);
            asteroidController.step(game, action, time);
            bulletController.step(game, action, time);
            enemyBulletController.step(game, action, time);
            powerupController.step(game, action, time);
            powerup2Controller.step(game, action, time);
            finalBossController.step(game, action, time);
        }
    }
}