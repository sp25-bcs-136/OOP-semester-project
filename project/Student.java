package com.SP25bcs136.project;


public class Student extends User {

    private StudentProfile profile;

    public Student(String email, String password) {
        super(email, password);
    }

    public StudentProfile getProfile() {
        return profile;
    }

    public void setProfile(StudentProfile profile) {
        if (profile != null) {
            this.profile = profile;
        }
    }

    public boolean hasProfile() {
        return profile != null;
    }
}



