package com.Space_Invader.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Leaderboard {
    private final List<ScoreEntry> scores;
    private final int maxEntries; // e.g., top 5 or top 10

    public Leaderboard(int maxEntries) {
        this.scores = new ArrayList<>();
        this.maxEntries = maxEntries;
    }

    // Add a new score entry
    public void addScore(String name, int score) {
        scores.add(new ScoreEntry(name, score));
        sortAndTrim();
    }

    // Return the top scores in descending order
    public List<ScoreEntry> getScores() {
        return scores;
    }

    private void sortAndTrim() {
        Collections.sort(scores, (a, b) -> Integer.compare(b.getScore(), a.getScore()));
        while (scores.size() > maxEntries) {
            scores.remove(scores.size() - 1);
        }
    }

    // Simple struct for (name, score)
    public static class ScoreEntry {
        private final String name;
        private final int score;

        public ScoreEntry(String name, int score) {
            this.name = name;
            this.score = score;
        }
        public String getName() { return name; }
        public int getScore() { return score; }
    }
}
