package com.Space_Invader.Viewer.Menu;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Leaderboard;
import com.Space_Invader.Viewer.Viewer;

import java.io.IOException;

public class LeaderboardViewer extends Viewer<Leaderboard> {
    public LeaderboardViewer(Leaderboard leaderboard) {
        super(leaderboard);
    }

    @Override
    public void drawElements(Gui gui) throws IOException {
        gui.clear();

        // Draw the leaderboard title at a certain position
        gui.drawText(new Position(10, 5), "Leaderboard", "#FFFFFF");

        int y = 7;
        for (Leaderboard.ScoreEntry entry : getModel().getScores()) {
            String line = entry.getName() + " : " + entry.getScore();
            gui.drawText(new Position(10, y), line, "#FFFFFF");
            y++;
        }

        gui.drawText(new Position(10, y + 2), "Press SELECT to return", "#FFFFFF");
        gui.refresh();
    }
}
