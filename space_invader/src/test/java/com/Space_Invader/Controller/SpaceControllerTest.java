package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Game.SpaceController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Spaceship;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.States.MenuState;
import com.Space_Invader.States.State;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpaceControllerTest {
    private SpaceController spaceController;
    private Game game;
    private Space space;
    private Spaceship spaceship;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize Space object with dimensions and score
        space = new Space(10, 10, 0);

        // Initialize spaceship with a starting position
        spaceship = new Spaceship(5, 5, 3);
        space.setSpaceship(spaceship);

        // Initialize all necessary lists in Space
        space.setWalls(new ArrayList<>());        // Initialize walls list
        space.setAsteroids(new ArrayList<>());    // Initialize asteroids list
        space.setBullets(new ArrayList<>());      // Initialize bullets list
        space.setEnemyBullets(new ArrayList<>()); // Initialize enemy bullets list
        space.setPowerUps(new ArrayList<>());     // Initialize power-ups list
        space.setPowerUp2(new ArrayList<>());     // Initialize second type of power-ups
        space.setFinalBosses(new ArrayList<>());  // Initialize final boss list

        // Create the controller under test
        spaceController = new SpaceController(space);

        // Mock the game object
        game = new Game();
    }


    @Test
    void testQuitGameSetsMenuState() throws IOException {
        // Simulate quit action
        spaceController.step(game, Gui.ACTION.QUIT, 0);

        // Verify that the game's state was set to MenuState
        assertTrue(game.state instanceof MenuState, "Game state should be set to MenuState on quit");
    }

    @Test
    void testGameOverSetsMenuState() throws IOException {
        // Reduce spaceship lives to 0
        space.getSpaceship().decreaseLifes();
        space.getSpaceship().decreaseLifes();
        space.getSpaceship().decreaseLifes();

        // Simulate a step in the game
        spaceController.step(game, Gui.ACTION.NONE, 0);

        // Verify that the game's state was set to MenuState
        assertTrue(game.state instanceof MenuState, "Game state should be set to MenuState when spaceship lives reach 0");
    }

    @Test
    void testNormalGameplayDoesNotChangeState() throws IOException {
        // Ensure spaceship has more than 0 lives

        // Set an initial state that is not MenuState
        State initialState = game.state;

        // Simulate normal gameplay with no special actions
        spaceController.step(game, Gui.ACTION.NONE, 0);

        // Verify that the game's state remains unchanged
        assertSame(initialState, game.state, "Game state should remain unchanged during normal gameplay");
    }


    @Test
    void testLeaderboardUpdatesOnGameOver() throws IOException {
        // Arrange: Set spaceship score
        space.getSpaceship().increaseScore();
        space.getSpaceship().increaseScore();

        // Reduce spaceship lives to 0
        space.getSpaceship().decreaseLifes();
        space.getSpaceship().decreaseLifes();
        space.getSpaceship().decreaseLifes();

        // Act: Simulate a step in the game to trigger leaderboard update
        spaceController.step(game, Gui.ACTION.NONE, 0);

        // Assert: Verify that the leaderboard contains the player's score
        boolean scoreFound = false;
        for (Leaderboard.ScoreEntry entry : Game.leaderboard.getScores()) {
            if (entry.getScore() == 200) { // Assuming scores are stored as "playerX: score"
                scoreFound = true;
                break;
            }
        }
        assertTrue(scoreFound, "Leaderboard should contain the player's final score of 2");
    }

}
