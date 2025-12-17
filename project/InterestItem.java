package com.SP25bcs136.project;

import java.util.List;

public class InterestItem {
    private final String question;
    private final List<FieldType> relatedFields;

    public InterestItem(String question, List<FieldType> relatedFields) {
        this.question = question;
        this.relatedFields = List.copyOf(relatedFields);
    }

    public String getQuestion() { return question; }
    public List<FieldType> getRelatedFields() { return relatedFields; }
}



