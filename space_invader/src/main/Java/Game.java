import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import java.io.IOException;

public class Game {
    private final TerminalScreen screen;
    private final Space space;
    private final ScheduledExecutorService gameLoop;

    public Game(int width, int heigt) throws IOException {
        Terminal terminal = new DefaultTerminalFactory()
        .setInitialTerminalSize(new TerminalSize(width, heigt)).createTerminal();
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);   // we don't need a cursor
        screen.startScreen();             // screens must be started
        screen.doResizeIfNecessary();     // resize screen if necessary

        space = new Space(width, heigt);
        gameLoop = Executors.newSingleThreadScheduledExecutor();
    }

    private void draw() throws IOException {
        screen.clear();
        space.draw(screen.newTextGraphics());
        screen.refresh();
    }

    private void processKey(KeyStroke key) {
        space.processKey(key);
    }

    public void run() throws IOException {
        // Start the game loop for asteroid movement
        gameLoop.scheduleAtFixedRate(() -> {
            try {
                space.verifyAsteroidCollisions();
                space.moveAsteroids(); // Move asteroids independently
                space.spawnAsteroids();
                space.verifyAsteroidCollisions();
                space.verifyBulletCollisions();
                space.moveBullets();
                space.verifyBulletCollisions();
                draw();                   // Redraw the game
            } catch (IOException e) {
                e.printStackTrace();
            }
        }, 0, 200, TimeUnit.MILLISECONDS); // Adjust the interval (e.g., 200ms)
        while (true) {
            draw();
            KeyStroke key = screen.readInput();
            if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                gameLoop.shutdownNow();
                screen.close();
                break;
            }
            if (key.getKeyType() == KeyType.EOF) {
                gameLoop.shutdownNow();
                screen.close();
                break;
            }
            processKey(key);
        }
    }
}