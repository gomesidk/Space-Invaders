package com.Space_Invader.Gui;

import com.Space_Invader.Model.Position;

import java.io.IOException;

public interface Gui {
    ACTION getNextAction() throws IOException;

    void drawSpaceship(Position position);

    void drawWall(Position position);

    void drawAsteroid(Position position);

    void drawBullet(Position position);

    void drawEnemyBullet(Position position);

    void drawPowerUp(Position position);

    void drawPowerUp2(Position position);

    void drawFinalBoss(Position position);

    void drawText(Position position, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT, SHOOT}
}
