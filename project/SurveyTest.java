package com.SP25bcs136.project;

import java.util.Arrays;

public class SurveyTest {
    private final QsCategory areYou;
    private final QsCategory canYou;
    private final QsCategory likeTo;

    public SurveyTest() {
        areYou = new QsCategory("Are You?");
        canYou = new QsCategory("Can You?");
        likeTo = new QsCategory("Like To?");
        loadQuestions();
    }

    private void loadQuestions() {

        areYou.addItem("Practical", Arrays.asList(FieldType.ENGINEERING, FieldType.SKILLED_TRADES));
        areYou.addItem("Curious", Arrays.asList(FieldType.SCIENCE, FieldType.IT, FieldType.TECHNOLOGY)); // placeholder mapping below
        areYou.addItem("Observant", Arrays.asList(FieldType.MEDICAL, FieldType.SOCIAL_SCIENCE, FieldType.ARTS));
        areYou.addItem("Patient", Arrays.asList(FieldType.MEDICAL, FieldType.TEACHING));
        areYou.addItem("Analytical", Arrays.asList(FieldType.SCIENCE, FieldType.ENGINEERING, FieldType.TECHNOLOGY));
        areYou.addItem("Imaginative", Arrays.asList(FieldType.ARTS, FieldType.MEDIA_DESIGN));
        areYou.addItem("Creative", Arrays.asList(FieldType.ARTS, FieldType.MEDIA_DESIGN, FieldType.FASHION_DESIGNING));
        areYou.addItem("Friendly", Arrays.asList(FieldType.TEACHING, FieldType.SOCIAL_SCIENCE, FieldType.BUSINESS));
        areYou.addItem("Helpful", Arrays.asList(FieldType.MEDICAL, FieldType.TEACHING, FieldType.SOCIAL_SCIENCE));
        areYou.addItem("Self-confident", Arrays.asList(FieldType.BUSINESS, FieldType.LAW));
        areYou.addItem("Organized", Arrays.asList(FieldType.BUSINESS, FieldType.TEACHING, FieldType.ENGINEERING));
        areYou.addItem("Detail-focused", Arrays.asList(FieldType.MEDICAL, FieldType.SCIENCE, FieldType.ENGINEERING));
        areYou.addItem("Social", Arrays.asList(FieldType.SOCIAL_SCIENCE, FieldType.BUSINESS, FieldType.MEDIA_DESIGN));
        areYou.addItem("Open-minded", Arrays.asList(FieldType.ARTS, FieldType.SOCIAL_SCIENCE));
        areYou.addItem("Persistent", Arrays.asList(FieldType.ENGINEERING, FieldType.BUSINESS, FieldType.SKILLED_TRADES));

        canYou.addItem("Fix simple mechanical or electrical things", Arrays.asList(FieldType.ENGINEERING, FieldType.SKILLED_TRADES));
        canYou.addItem("Solve everyday problems logically", Arrays.asList(FieldType.ENGINEERING, FieldType.SCIENCE, FieldType.TECHNOLOGY));
        canYou.addItem("Solve math problems", Arrays.asList(FieldType.ENGINEERING, FieldType.SCIENCE, FieldType.TECHNOLOGY));
        canYou.addItem("Understand physical or real-life concepts", Arrays.asList(FieldType.ENGINEERING, FieldType.MEDICAL, FieldType.SCIENCE));
        canYou.addItem("Write stories, poetry, or music", Arrays.asList(FieldType.ARTS, FieldType.MEDIA_DESIGN));
        canYou.addItem("Sketch, draw, or design", Arrays.asList(FieldType.MEDIA_DESIGN, FieldType.ARTS, FieldType.FASHION_DESIGNING));
        canYou.addItem("Explain things clearly", Arrays.asList(FieldType.TEACHING, FieldType.BUSINESS, FieldType.LAW));
        canYou.addItem("Understand how people feel", Arrays.asList(FieldType.PSYCHOLOGY, FieldType.SOCIAL_SCIENCE, FieldType.MEDICAL));
        canYou.addItem("Stay focused on long tasks", Arrays.asList(FieldType.SCIENCE, FieldType.ENGINEERING, FieldType.TEACHING));
        canYou.addItem("Lead or guide a group", Arrays.asList(FieldType.BUSINESS, FieldType.TEACHING, FieldType.LAW));
        canYou.addItem("Organize events or activities", Arrays.asList(FieldType.BUSINESS, FieldType.TEACHING));
        canYou.addItem("Think of creative alternatives", Arrays.asList(FieldType.ARTS, FieldType.BUSINESS, FieldType.ENGINEERING));
        canYou.addItem("Learn new things quickly", Arrays.asList(FieldType.SCIENCE, FieldType.TECHNOLOGY, FieldType.MEDICAL));
        canYou.addItem("Work with your hands (crafts/manual tasks)", Arrays.asList(FieldType.SKILLED_TRADES, FieldType.ARTS));
        canYou.addItem("Manage time and tasks well", Arrays.asList(FieldType.BUSINESS, FieldType.TEACHING, FieldType.ENGINEERING));


        likeTo.addItem("Work outdoors", Arrays.asList(FieldType.SKILLED_TRADES, FieldType.SCIENCE));
        likeTo.addItem("Explore new ideas", Arrays.asList(FieldType.SCIENCE, FieldType.ARTS));
        likeTo.addItem("Read fiction, stories, or poetry", Arrays.asList(FieldType.ARTS, FieldType.MEDIA_DESIGN));
        likeTo.addItem("Read about science or facts", Arrays.asList(FieldType.SCIENCE, FieldType.MEDICAL));
    likeTo.addItem("Work on crafts or handmade items", Arrays.asList(FieldType.ARTS, FieldType.SKILLED_TRADES));
        likeTo.addItem("Take photographs or create visuals", Arrays.asList(FieldType.MEDIA_DESIGN, FieldType.ARTS));
        likeTo.addItem("Work in groups", Arrays.asList(FieldType.BUSINESS, FieldType.TEACHING));
        likeTo.addItem("Help others or do volunteer work", Arrays.asList(FieldType.MEDICAL, FieldType.SOCIAL_SCIENCE, FieldType.TEACHING));
        likeTo.addItem("Play sports or stay physically active", Arrays.asList(FieldType.SKILLED_TRADES, FieldType.SOCIAL_SCIENCE));
        likeTo.addItem("Start your own project or campaign", Arrays.asList(FieldType.BUSINESS, FieldType.MEDIA_DESIGN));
        likeTo.addItem("Follow clear rules and procedures", Arrays.asList(FieldType.LAW, FieldType.ENGINEERING, FieldType.BUSINESS));
      likeTo.addItem("Work with numbers", Arrays.asList(FieldType.BUSINESS, FieldType.SCIENCE));
        likeTo.addItem("Work with people", Arrays.asList(FieldType.TEACHING, FieldType.BUSINESS, FieldType.SOCIAL_SCIENCE));
        likeTo.addItem("Work alone quietly", Arrays.asList(FieldType.SCIENCE, FieldType.ARTS));
        likeTo.addItem("Observe human behavior or reactions", Arrays.asList(FieldType.SOCIAL_SCIENCE, FieldType.PSYCHOLOGY));
    }

    public QsCategory getAreYou() { return areYou; }
    public QsCategory getCanYou() { return canYou; }
    public QsCategory getLikeTo() { return likeTo; }
}
