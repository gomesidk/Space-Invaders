package com.Space_Invader.Model.Game.Elements;

public class FinalBoss extends Element {
    private int lifes;

    public FinalBoss(int x, int y) {
        super(x, y);
        this.lifes = 5;
    }

    public void decreaseLifes() {
        this.lifes--;
    }

    public void increaseLifes() { this.lifes++; }

    public int getLifes() {
        return lifes;
    }


}
