package com.Space_Invader.States;

import com.Space_Invader.Controller.Controller;
import com.Space_Invader.Controller.Menu.MenuController;
import com.Space_Invader.Model.Menu.Menu;
import com.Space_Invader.Viewer.Viewer;
import com.Space_Invader.Viewer.Menu.MenuViewer;

public class MenuState extends State<Menu> {
    public MenuState(Menu model) {
        super(model);
    }

    @Override
    protected Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}
