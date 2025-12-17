package com.SP25bcs136.project;


public class FieldScore implements Comparable<FieldScore> {
    private final FieldType field;
    private int score;

    public FieldScore(FieldType field) {
        this.field = field;
        this.score = 0;
    }
    public FieldScore(FieldType field, int score) {
        this.field = field;
        this.score = score;
    }


    public FieldType getField() { return field; }
    public int getScore() { return score; }

    public void addPoint() { score++; }

    @Override
    public int compareTo(FieldScore o) {
        return Integer.compare(o.score, this.score); // descending
    }

    @Override
    public String toString() {
        return field.name() + ": " + score;
    }

}
