package com.SP25bcs136.project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Objects;

public class ProfileScreen {
    private VBox root;
    private Scene scene;

    public ProfileScreen(Stage stage, CareerCounselingSystem system) {
        Student student = system.getLoggedInStudent();

        Label title = new Label("Student Profile");
        title.getStyleClass().add("title"); // CSS for big, bold title

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField ageField = new TextField();
        ageField.setPromptText("Age");

        ComboBox<Gender> genderBox = new ComboBox<>();
        genderBox.getItems().addAll(Gender.values());
        genderBox.setPromptText("Select Gender");

        ComboBox<Integer> gradeBox = new ComboBox<>();
        gradeBox.getItems().addAll(8, 9, 10, 11, 12);
        gradeBox.setPromptText("Select Grade");

        Label messageLabel = new Label();

        Button nextBtn = new Button("Proceed to Test");
        nextBtn.getStyleClass().add("primary-btn");

        nextBtn.setOnAction(e -> {
            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                Gender gender = genderBox.getValue();
                Integer grade = gradeBox.getValue();

                if (name.isEmpty() || gender == null || grade == null) {
                    messageLabel.setText("Please fill all fields.");
                    return;
                }

                student.setProfile(new StudentProfile(name, age, gender, grade));
                new TestScreen(stage, system);

            } catch (NumberFormatException ex) {
                messageLabel.setText("Age must be a number.");
            }
        });
        GridPane form = new GridPane();
        form.setVgap(10);
        form.setHgap(10);
        form.setAlignment(Pos.CENTER);

        form.add(new Label("Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Age:"), 0, 1);
        form.add(ageField, 1, 1);
        form.add(new Label("Gender:"), 0, 2);
        form.add(genderBox, 1, 2);
        form.add(new Label("Grade:"), 0, 3);
        form.add(gradeBox, 1, 3);

        nameField.setMaxWidth(Double.MAX_VALUE);
        ageField.setMaxWidth(Double.MAX_VALUE);
        genderBox.setMaxWidth(Double.MAX_VALUE);
        gradeBox.setMaxWidth(Double.MAX_VALUE);
        nextBtn.setMaxWidth(Double.MAX_VALUE);

        this.root = new VBox(20, title, form, nextBtn, messageLabel);
        this.root.setAlignment(Pos.CENTER);
        this.root.setPadding(new Insets(25));
        this.root.setPickOnBounds(false); // ensures clicks go to children

        StackPane screen = new StackPane(this.root);
        screen.getStyleClass().add("profile-bg"); // CSS background
        screen.setPrefSize(900, 600);
        this.scene = new Scene(screen);
        this.scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()
        );

        stage.setScene(this.scene);
        stage.setResizable(true);

        nameField.requestFocus();
        stage.show();
    }

    public VBox getRoot() { return root; }
    public Scene getScene() { return scene; }
}



