package com.Space_Invader.Model.Game.Elements;

public class Spaceship extends Element {
    private int lifes;

    public Spaceship(int x, int y) {
        super(x, y);
        this.lifes = 5;
    }

    public void decreaseLifes() {
        this.lifes--;
    }

    public int getLifes() {
        return lifes;
    }
}
