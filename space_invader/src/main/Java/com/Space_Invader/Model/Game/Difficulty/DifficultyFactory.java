package com.Space_Invader.Model.Game.Difficulty;

public class DifficultyFactory {
    public static Difficulty createDifficulty(String level) {
        if (level == null) {
            throw new IllegalArgumentException("Difficulty level cannot be null.");
        }
        level = level.trim().toLowerCase();
        System.out.println("Difficulty factory received level: '" + level + "'");
        switch (level) {
            case "easy":
                System.out.println("Creating EasyDifficulty");
                return new EasyDifficulty();
            case "medium":
                System.out.println("Creating MediumDifficulty");
                return new MediumDifficulty();
            case "hard":
                System.out.println("Creating HardDifficulty");
                return new HardDifficulty();
            default:
                throw new IllegalArgumentException("Invalid difficulty level: " + level);
        }
    }
}
