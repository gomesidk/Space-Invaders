package com.Space_Invader.Controller;

import com.Space_Invader.Controller.Menu.MenuController;
import com.Space_Invader.Game;
import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Arena.LoaderSpaceBuilder;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.GameState;
import com.Space_Invader.States.LeaderboardState;
import com.Space_Invader.States.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MenuControllerTest {
    private Menu menu;
    private MenuController menuController;
    private Game game;

    @BeforeEach
    void setUp() throws IOException {
        // Initialize menu
        menu = new Menu();

        // Initialize menu controller
        menuController = new MenuController(menu);

        // Initialize the game
        game = new Game();
    }

    @Test
    void testUpActionMovesSelectionUp() throws IOException {
        // Arrange: Set the current selection to the second entry
        menu.nextEntry();

        // Act: Move selection up
        menuController.step(game, Gui.ACTION.UP, 0);

        // Assert: Verify the selection is now on the first entry
        assertTrue(menu.isSelectedStart(), "UP action should move selection to 'Start'");
    }

    @Test
    void testDownActionMovesSelectionDown() throws IOException {
        // Arrange: Ensure selection starts at the first entry
        assertTrue(menu.isSelectedStart());

        // Act: Move selection down
        menuController.step(game, Gui.ACTION.DOWN, 0);

        // Assert: Verify the selection is now on the second entry
        assertTrue(menu.isSelectedLeaderboard(), "DOWN action should move selection to 'Leaderboard'");
    }

    @Test
    void testSelectStartBeginsNewGame() throws IOException {
        // Arrange: Ensure 'Start' is selected
        menu.isSelectedStart();

        // Act: Trigger SELECT action
        menuController.step(game, Gui.ACTION.SELECT, 0);

        // Assert: Verify the game state is now a `GameState`
        assertTrue(game.state instanceof GameState, "SELECT on 'Start' should set game state to GameState");
    }


}
