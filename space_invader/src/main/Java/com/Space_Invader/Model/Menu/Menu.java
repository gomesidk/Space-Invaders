package com.Space_Invader.Model.Menu;

import java.util.Arrays;
import java.util.List;

public class Menu {
    private final List<String> entries;
    private int currentEntry = 0;
    private int selectedDifficulty = 0; // 0 = Easy, 1 = Medium, 2 = Hard

    public Menu() {
        this.entries = Arrays.asList("Start", "Difficulty: Easy", "Exit");
    }


    public void nextEntry() {
        currentEntry++;
        if (currentEntry > this.entries.size() - 1)
            currentEntry = 0;
    }

    public void cycleDifficulty() {
        if (currentEntry == 1) { // Only allow cycling when the "Difficulty" entry is selected
            selectedDifficulty = (selectedDifficulty + 1) % 3; // Cycle between 0, 1, and 2
            entries.set(1, "Difficulty: " + getSelectedDifficulty()); // Update the difficulty text
        }
    }

    public String getSelectedDifficulty() {
        if (selectedDifficulty == 0) return "easy";
        else if (selectedDifficulty == 1) return "medium";
        else return "hard";
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0)
            currentEntry = this.entries.size() - 1;
    }

    public int getintSelectedDifficulty() {
        return selectedDifficulty; // This will return the integer value (0, 1, or 2)
    }

    public String getEntry(int i) {
        return entries.get(i);
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public boolean isSelectedExit() {
        return isSelected(2);
    }

    public boolean isSelectedStart() {
        return isSelected(0);
    }

    public int getNumberEntries() {
        return this.entries.size();
    }
}
