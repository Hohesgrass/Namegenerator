package com.example.examplefeature.ui;

import com.vaadin.flow.component.html.Paragraph;

import com.vaadin.flow.component.combobox.MultiSelectComboBox;

import com.vaadin.flow.component.html.H1;

import com.example.base.ui.ViewTitle;
import com.example.examplefeature.Task;
import com.example.examplefeature.TaskService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;


import static com.vaadin.flow.spring.data.VaadinSpringDataHelpers.toSpringPageRequest;

@Route(value = "")
@PageTitle("Task List")
@Menu(order = 0, icon = "icons/clipboard-check.svg", title = "Task List")
class TaskListView extends VerticalLayout {

    private final TaskService taskService;


    TaskListView(TaskService taskService) {
        this.taskService = taskService;




        var toolbar = new HorizontalLayout();
toolbar.setFlexGrow(1);
        toolbar.setWrap(true);
        toolbar.setWidthFull();

        var dateTimeFormatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM).withLocale(getLocale())
                .withZone(ZoneId.systemDefault());
        var dateFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(getLocale());



var empty = new Span("");
        var names = new String[][] {
                {"Alex", "Morgan"}, {"Sam", "Taylor"}, {"Jordan", "Lee"}
        };

        setSizeFull();
add(toolbar, empty);
H1 nameGenerator = new H1("Name Generator");
add(nameGenerator);
MultiSelectComboBox<LabelAndValue> selectCountry = new MultiSelectComboBox<>("Select Country");
selectCountry.setItems(new LabelAndValue("First", "first"), new LabelAndValue("Second", "second"), new LabelAndValue("Third", "third"), new LabelAndValue("Fourth", "fourth"));
selectCountry.setItemLabelGenerator(LabelAndValue::label);
selectCountry.setClassName("Country");
Button generate = new Button("Generate");
add(selectCountry);
add(generate);
Paragraph loremIpsumDolorSitAm = new Paragraph("First Name");
loremIpsumDolorSitAm.getElement().getThemeList().add("large");
loremIpsumDolorSitAm.setWidth("200");
HorizontalLayout horizontallayout = new HorizontalLayout();
horizontallayout.add(loremIpsumDolorSitAm);
add(horizontallayout);
Paragraph lastName = new Paragraph("Last Name");
lastName.setWidth("200");
lastName.getElement().getThemeList().add("large");
horizontallayout.add(lastName);
    }

    private void createTask() {
        Notification.show("Task added", 3000, Notification.Position.BOTTOM_END)
                .addThemeVariants(NotificationVariant.SUCCESS);
    }
public record LabelAndValue(String label, String value, boolean enabled) {

    LabelAndValue(String label, String value) {
        this(label, value, true);
    }
}
}
