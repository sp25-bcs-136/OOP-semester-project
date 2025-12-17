package com.SP25bcs136.project;

public class StudentProfile {

    private String name;
    private int age;
    private Gender gender;
    private int grade;

    private FieldType recommendedField;

    public StudentProfile(String name, int age, Gender gender, int grade) {
        this.name = name;
        this.age = Math.max(0, age);
        this.gender = gender;
        this.grade = Math.max(1, grade);
    }
    public boolean isProfileComplete() {
        return name != null && !name.isBlank() && age > 0 && grade > 0;

    }
    public void setRecommendedField(FieldType field) {
        this.recommendedField = field;
    }
    public FieldType getRecommendedField() {
        return recommendedField;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGrade() {
        return grade;
    }
}






