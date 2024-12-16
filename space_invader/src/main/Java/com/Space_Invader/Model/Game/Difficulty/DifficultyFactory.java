package com.Space_Invader.Model.Game.Difficulty;

public class DifficultyFactory {
    public static Difficulty createDifficulty(String level) {
        switch (level.toLowerCase()) {
            case "easy":
                return new EasyDifficulty();
            case "medium":
                return new MediumDifficulty();
            case "hard":
                return new HardDifficulty();
            default:
                throw new IllegalArgumentException("Invalid difficulty level: " + level);
        }
    }
}
