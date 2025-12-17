package com.SP25bcs136.project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Objects;
public class RegisterScreen {

    private StackPane root;
    private Scene scene;

    public RegisterScreen(Stage stage, CareerCounselingSystem system) {
        createUI(stage, system);
    }

    private void createUI(Stage stage, CareerCounselingSystem system) {


        Label title = new Label("REGISTER");
        title.getStyleClass().add("app-title");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(320);
        emailField.setPrefHeight(50);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(320);
        passwordField.setPrefHeight(50);

        Label messageLabel = new Label();

        Button registerBtn = new Button("Register");
        registerBtn.setMaxWidth(260);
        registerBtn.setPrefHeight(38);

        Button backBtn = new Button("Back to Login");
        backBtn.setMaxWidth(260);
        backBtn.setPrefHeight(38);

        VBox formBox = new VBox(20, title, emailField, passwordField, registerBtn, backBtn, messageLabel);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(25));
        formBox.setMaxWidth(350);
        formBox.getStyleClass().add("register-form");

        root = new StackPane(formBox);
        root.setPrefSize(900, 600); // default pref size
        root.getStyleClass().add("register-bg");

        scene = new Scene(root);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()
        );

        registerBtn.setOnAction(e -> {
            Result<Student> result = system.getRegisterService()
                    .registerStudent(emailField.getText(), passwordField.getText());

            if (result.isSuccess()) {
                messageLabel.setText("Registration successful. Please login.");
                messageLabel.setStyle("-fx-text-fill: green;");
            } else {
                messageLabel.setText(result.getMessage());
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        });

        backBtn.setOnAction(e -> {
            LoginScreen ls = new LoginScreen(stage, system);
            stage.setScene(ls.getScene()); // safe switch
        });

        stage.setScene(scene);
        stage.setResizable(true); // resizing allowed
        stage.show();
    }

    public StackPane getRoot() { return root; }
    public Scene getScene() { return scene; }
}

