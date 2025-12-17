package com.SP25bcs136.project;
import java.util.ArrayList;
import java.util.List;

public class QsCategory {

    private final String title;
    private final List<InterestItem> items = new ArrayList<>();

    public QsCategory(String title) {
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Category title cannot be empty");
        this.title = title;
    }

    public void addItem(String question, List<FieldType> fields) {
        items.add(new InterestItem(question, fields));
    }

    public List<InterestItem> getItems() {
        return List.copyOf(items);
    }

    public String getTitle() {
        return title;
    }
}


