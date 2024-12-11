package com.Space_Invader.Viewer.Game;

import com.Space_Invader.Gui.Gui;
import com.Space_Invader.Model.Game.Elements.Element;

public interface ElementViewer<T extends Element> {
    void draw(T element, Gui gui);
}
