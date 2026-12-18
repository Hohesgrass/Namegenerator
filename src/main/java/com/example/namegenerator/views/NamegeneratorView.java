package com.example.namegenerator.views;


import com.vaadin.flow.component.button.Button;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

import com.vaadin.flow.component.html.Paragraph;

import com.vaadin.flow.component.select.Select;

import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.html.H1;

@Route("generator")
@PageTitle("Namegenerator")
@Menu(order = 1, icon = "icons/clipboard-check.svg", title = "Namegenerator")
public class NamegeneratorView extends VerticalLayout {

    public NamegeneratorView() {
        add(new H1("Namegenerator"));
Select<LabelAndValue> select = new Select<>("Select");
select.setItems(new LabelAndValue("First", "first"), new LabelAndValue("Second", "second"), new LabelAndValue("Third", "third", false), new LabelAndValue("Fourth", "fourth"));
select.setItemLabelGenerator(LabelAndValue::label);
select.setItemEnabledProvider(LabelAndValue::enabled);
add(select);
Paragraph loremIpsumDolorSitAm = new Paragraph("Firstname");
loremIpsumDolorSitAm.getElement().getThemeList().add("large");
HorizontalLayout horizontallayout = new HorizontalLayout();
horizontallayout.add(loremIpsumDolorSitAm);
Paragraph loremIpsumDolorSitAm3 = new Paragraph("Lastname");
loremIpsumDolorSitAm3.getElement().getThemeList().add("large");
horizontallayout.add(loremIpsumDolorSitAm3);
add(horizontallayout);
Button generate = new Button("Generate");

        generate.addClickListener(event -> {
            String firstname = "test";
            String lastname = "test";
            loremIpsumDolorSitAm.setText(firstname);
            loremIpsumDolorSitAm3.setText(lastname);
        });

add(generate);



    }



public record LabelAndValue(String label, String value, boolean enabled) {

    LabelAndValue(String label, String value) {
        this(label, value, true);
    }
}
}
