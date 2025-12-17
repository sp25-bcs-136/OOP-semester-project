package com.SP25bcs136.project;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ScoringEngine {

    private final List<FieldScore> scores = new ArrayList<>();

    public ScoringEngine() {
        resetEngine();
    }

    public void recordAnswer(InterestItem item, boolean yes) {
        if (!yes) return;

        for (FieldType ft : item.getRelatedFields()) {
            for (FieldScore fs : scores) {
                if (fs.getField() == ft) {
                    fs.addPoint();
                    break;
                }
            }
        }
    }

    public List<FieldScore> getSortedScores() {
        List<FieldScore> copy = new ArrayList<>();
        for (FieldScore fs : scores) {
            FieldScore c = new FieldScore(fs.getField());
            for (int i = 0; i < fs.getScore(); i++) {
                c.addPoint();
            }
            copy.add(c);
        }
        Collections.sort(copy);
        return copy;
    }

    public FieldType getTopField() {
        return scores.stream()
                .max(Comparator.comparingInt(FieldScore::getScore))
                .map(FieldScore::getField)
                .orElse(null);
    }

    public void resetEngine() {
        scores.clear();
        for (FieldType f : FieldType.values()) {
            scores.add(new FieldScore(f));
        }
    }
}


