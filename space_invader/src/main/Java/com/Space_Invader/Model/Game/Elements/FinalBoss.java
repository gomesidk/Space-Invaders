package com.Space_Invader.Model.Game.Elements;

public class FinalBoss extends Element {
    private int lifes;

    public FinalBoss(int x, int y) {
        super(x, y);
        this.lifes = 5;
    }

    public FinalBoss(int x, int y, int lifes) {            //used for testing
        super(x, y);
        this.lifes = lifes;
    }

    public void decreaseLifes() {
        this.lifes--;
    }

    public int getLifes() {
        return lifes;
    }

}
