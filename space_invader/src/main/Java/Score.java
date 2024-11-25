import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Score {
    private int score;

    public Score() {
        this.score = 0;
    }

    public int getScore() {
        return score;
    }

    public void increment(int value) {
        score += value;
    }

    public void draw(TextGraphics graphics, int x, int y) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        graphics.putString(new TerminalPosition(x, y), "Score: " + score);
    }

    @Override
    public String toString() {
        return String.valueOf(score); // Ensures the value is returned as a string
    }
}
