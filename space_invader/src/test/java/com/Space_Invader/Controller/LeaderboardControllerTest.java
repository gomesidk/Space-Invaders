package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Menu.LeaderboardController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LeaderboardControllerTest {
    private Leaderboard leaderboard;
    private LeaderboardController leaderboardController;
    private Game game;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize the leaderboard with a capacity of 5
        leaderboard = new Leaderboard(5);

        // Initialize the leaderboard controller
        leaderboardController = new LeaderboardController(leaderboard);

        // Initialize the game
        game = new Game();
    }

    @Test
    void testStepActionSelectReturnsToMenu() throws IOException {
        // Act: Call step with Gui.ACTION.SELECT
        leaderboardController.step(game, Gui.ACTION.SELECT, 0);

        // Assert: Verify the game state is set to MenuState
        assertTrue(game.state instanceof MenuState, "Game state should be MenuState after SELECT action");
    }

    @Test
    void testStepActionQuitReturnsToMenu() throws IOException {
        // Act: Call step with Gui.ACTION.QUIT
        leaderboardController.step(game, Gui.ACTION.QUIT, 0);

        // Assert: Verify the game state is set to MenuState
        assertTrue(game.state instanceof MenuState, "Game state should be MenuState after QUIT action");
    }

    @Test
    void testStepActionNoneDoesNotChangeState() throws IOException {
        // Capture the initial state
        var initialState = game.state;

        // Act: Call step with Gui.ACTION.NONE
        leaderboardController.step(game, Gui.ACTION.NONE, 0);

        // Assert: Verify the game state remains unchanged
        assertTrue(game.state == initialState, "Game state should remain unchanged when action is NONE");
    }
}
