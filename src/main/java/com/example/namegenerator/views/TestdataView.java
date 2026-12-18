package com.example.namegenerator.views;


import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("testdata")
@PageTitle("Testdatengenerator")
@Menu(order = 1, icon = "icons/clipboard-check.svg", title = "Testdatengenerator")
public class TestdataView extends VerticalLayout {

    public TestdataView() {
        add(new H1("Testdatengenerator"));
    }
}
