package com.Space_Invader;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.*;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.util.*;

public class Leaderboard {
    private static TreeMap<Integer, String> leaderboard = new TreeMap<>(Collections.reverseOrder());

    public static void main(String[] args) throws IOException {
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        Screen screen = terminalFactory.createScreen();
        screen.startScreen();

        while (true) {
            // Simulating the player dying and prompting for a name
            int playerScore = simulateGameAndGetScore(); // Placeholder for a game score
            String playerName = getNameFromPlayer(screen);

            if (playerName != null) {
                leaderboard.put(playerScore, playerName);
                displayLeaderboard(screen);
            }

            // Option to quit the loop
            if (!askToPlayAgain(screen)) {
                break;
            }
        }
        screen.stopScreen();
    }

    // Simulates game logic to return a random score (replace this with your game logic)
    private static int simulateGameAndGetScore() {
        Random random = new Random();
        return random.nextInt(1000); // Random score between 0 and 999
    }

    // Gets a 3-letter name from the player
    private static String getNameFromPlayer(Screen screen) throws IOException {
        StringBuilder name = new StringBuilder();
        boolean finished = false;

        while (!finished) {
            screen.clear();
            screen.newTextGraphics().putString(2, 1, "Enter your 3-letter name: " + name.toString());
            screen.refresh();

            KeyStroke keyStroke = screen.readInput();
            if (keyStroke.getKeyType() == KeyType.Character && name.length() < 3) {
                name.append(keyStroke.getCharacter());
            } else if (keyStroke.getKeyType() == KeyType.Backspace && !name.isEmpty()) {
                name.deleteCharAt(name.length() - 1);
            } else if (keyStroke.getKeyType() == KeyType.Enter && name.length() == 3) {
                finished = true;
            }
        }
        return name.toString().toUpperCase();
    }

    // Displays the leaderboard
    private static void displayLeaderboard(Screen screen) throws IOException {
        screen.clear();
        TextGraphics textGraphics = screen.newTextGraphics();

        textGraphics.setForegroundColor(TextColor.ANSI.YELLOW);
        textGraphics.putString(2, 1, "Leaderboard:");
        textGraphics.setForegroundColor(TextColor.ANSI.WHITE);

        int row = 3;
        int rank = 1;
        for (Map.Entry<Integer, String> entry : leaderboard.entrySet()) {
            textGraphics.putString(2, row++, rank++ + ". " + entry.getValue() + " - " + entry.getKey() + " points");
        }

        textGraphics.putString(2, row + 1, "Press any key to continue...");
        screen.refresh();
        screen.readInput();
    }

    // Ask the player if they want to play again
    private static boolean askToPlayAgain(Screen screen) throws IOException {
        screen.clear();
        TextGraphics textGraphics = screen.newTextGraphics();
        textGraphics.putString(2, 1, "Do you want to play again? (Y/N)");
        screen.refresh();

        while (true) {
            KeyStroke keyStroke = screen.readInput();
            if (keyStroke.getKeyType() == KeyType.Character) {
                char c = Character.toLowerCase(keyStroke.getCharacter());
                return c == 'y';
            }
        }
    }
}
