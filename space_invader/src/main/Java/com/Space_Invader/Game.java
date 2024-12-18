package com.Space_Invader;

import com.Space_Invader.Gui.LanternaGui;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.States.MenuState;
import com.Space_Invader.States.State;

import java.io.IOException;


public class Game {
    private final LanternaGui gui;
    private State state;
    public static final Leaderboard leaderboard = new Leaderboard(5);
    private static int playerCount = 0;

    public static String getNextPlayerName() {
        playerCount++;
        return "player" + playerCount;
    }


    public Game() throws IOException {
        this.gui = new LanternaGui(60, 60);
        this.state = new MenuState(new Menu());
    }

    public static void main(String[] args) throws IOException {
        new Game().start();
    }

    public void setState(State state) {
        this.state = state;
    }

    private void start() throws IOException {
        int FPS = 10;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            System.out.println("Main loop, state is: " + state.getClass().getSimpleName());
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
        }
        System.out.println("Game ended because state is null");
        gui.close();
    }
}
