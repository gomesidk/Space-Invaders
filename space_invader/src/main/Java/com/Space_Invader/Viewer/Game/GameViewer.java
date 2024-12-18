package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Position;
import com.Space_Invader.Model.Game.Arena.Space;
import com.Space_Invader.Model.Game.Elements.Element;
import com.Space_Invader.Viewer.Viewer;

import java.util.List;

public class GameViewer extends Viewer<Space> {
    public GameViewer(Space space) {
        super(space);
    }

    @Override
    public void drawElements(Gui gui) {
        drawElements(gui, getModel().getWalls(), new WallViewer());
        drawElements(gui, getModel().getAsteroids(), new AsteroidsViewer());
        drawElement(gui, getModel().getSpaceship(), new SpaceshipViewer());
        drawElements(gui, getModel().getBullets(), new BulletViewer());
        drawElements(gui, getModel().getPowerUps(), new PowerUpViewer());
        drawElements(gui, getModel().getPowerUp2(), new PowerUp2Viewer());
        drawElements(gui, getModel().getFinalBosses(), new FinalBossViewer());
        drawElements(gui, getModel().getEnemyBullets(), new EnemyBulletsViewer());


        gui.drawText(new Position(0, 0), "Lives: " + getModel().getSpaceship().getLifes(), "#FFD700");
        gui.drawText(new Position(25, 0), "Score: " + getModel().getSpaceship().getScore(), "#FFD700");

    }

    private <T extends Element> void drawElements(Gui gui, List<T> elements, ElementViewer<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(Gui gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}
