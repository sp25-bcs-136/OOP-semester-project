package com.SP25bcs136.project;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.io.*;


public class PersistenceService {

    private static final String RESULTS_FOLDER = "results";
    public static void saveProfileAndResult(Student student, List<FieldScore> scores) {
        File folder = new File(RESULTS_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
        String studentName = student.getProfile().getName().replaceAll("\\s+", "_");
        String filename = RESULTS_FOLDER + "/" + studentName + "_Result.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            StudentProfile profile = student.getProfile();

            writer.write("===== Student Profile =====\n");
            writer.write("Name: " + profile.getName() + "\n");
            writer.write("Age: " + profile.getAge() + "\n");
            writer.write("Grade: " + profile.getGrade() + "\n");

            writer.write("Recommended Field: " + profile.getRecommendedField() + "\n\n");

            writer.write("\nFile saved successfully: " + filename + "\n");
            System.out.println("Result saved for " + student.getProfile().getName());

        } catch (IOException e) {
            System.err.println("Error saving profile and result: " + e.getMessage());
        }
    }

    public static void readProfileAndResult(String studentName) {
        String filename = RESULTS_FOLDER + "/" + studentName.replaceAll("\\s+", "_") + "_Result.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}


