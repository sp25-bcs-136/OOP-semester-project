package com.SP25bcs136.project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Objects;
public class LoginScreen {

    private StackPane root;
    private Scene scene;

    public LoginScreen(Stage stage, CareerCounselingSystem system) {
        createUI(stage, system);
    }

    private void createUI(Stage stage, CareerCounselingSystem system) {

        Label title = new Label("CAREER COUNSELING ");
        title.setMaxWidth(Double.MAX_VALUE);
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

        Button loginBtn = new Button("Login");
        loginBtn.getStyleClass().add("button-success");

        Button registerBtn = new Button("First time? => Register");

        VBox formBox = new VBox(20, emailField, passwordField, loginBtn, registerBtn, messageLabel);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(25));
        formBox.setMaxWidth(350);
        formBox.getStyleClass().add("login-form");

        VBox rootBox = new VBox(30, title, formBox);
        rootBox.setAlignment(Pos.CENTER); // center everything vertically & horizontally

        root = new StackPane(rootBox);
        root.setPrefSize(900, 600);
        root.getStyleClass().add("login-bg");

        rootBox.setMaxWidth(700); // enough for title



        // ---- Scene ----
        scene = new Scene(root);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()
        );

        // ---- Actions ----
        loginBtn.setOnAction(e -> {
            Result<Student> result = system.getLoginService()
                    .login(emailField.getText(), passwordField.getText());

            if (result.isSuccess()) {
                system.setLoggedInStudent(result.getValue());
                ProfileScreen ps = new ProfileScreen(stage, system);
                stage.setScene(ps.getScene()); // safe switch
            } else {
                messageLabel.setText(result.getMessage());
                messageLabel.getStyleClass().setAll("label-error");
            }
        });

        registerBtn.setOnAction(e -> {
            RegisterScreen rs = new RegisterScreen(stage, system);
            stage.setScene(rs.getScene()); // safe switch
        });

        // ---- Set initial scene ----
        stage.setScene(scene);
        stage.setResizable(true); // resizing allowed
        stage.show();
    }

    public StackPane getRoot() { return root; }
    public Scene getScene() { return scene; }
}
