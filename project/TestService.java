package com.SP25bcs136.project;

import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class TestService {

    private final SurveyTest survey;
    private final ScoringEngine engine;

    public TestService(SurveyTest survey) {
        this.survey = survey;
        this.engine = new ScoringEngine();
    }

    public void conductTest(Student student, Predicate<InterestItem> answerProvider) {

        askCategory(student, survey.getAreYou().getItems(), answerProvider);
        askCategory(student, survey.getCanYou().getItems(), answerProvider);
        askCategory(student, survey.getLikeTo().getItems(), answerProvider);

        FieldType top = engine.getTopField();
        student.getProfile().setRecommendedField(top);
    }


    public void conductTestConsole(Student student) {
        Scanner sc = new Scanner(System.in);
        conductTest(student, item -> {
            System.out.print(item.getQuestion() + " (y/n): ");
            String line = sc.nextLine().trim().toLowerCase();
            return line.equals("y") || line.equals("yes");
        } );
    }

    private void askCategory(Student student, List<InterestItem> items, Predicate<InterestItem> answerProvider) {
        for (InterestItem item : items) {
            boolean yes = answerProvider.test(item);
            engine.recordAnswer(item, yes);
        }
    }

    public List<FieldScore> getScores() {
        return engine.getSortedScores();
    }

    public FieldType getTopRecommendation() {
        return engine.getTopField();
    }

    public void reset() {
        engine.resetEngine();
    }
}

