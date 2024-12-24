package com.Space_Invader.Model.Game.Elements;

public class Spaceship extends Element {
    private int lifes;
    private int score;

    public Spaceship(int x, int y) {
        super(x, y);
        this.lifes = 5;
        this.score = 0;
    }

    public Spaceship(int x, int y, int lifes) {               //used for testing
        super(x, y);
        this.lifes = lifes;
        this.score = 0;
    }

    public void decreaseLifes() {
        this.lifes--;
    }

    public void increaseLifes() { this.lifes++; }

    public int getLifes() {
        return lifes;
    }

    public int getScore() {return score; }

    public void increaseScore() { this.score += 100; }


}
