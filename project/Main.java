package com.SP25bcs136.project;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        CareerCounselingSystem system = new CareerCounselingSystem();
        stage.setTitle("Career Counseling System");

        new LoginScreen(stage, system);

        stage.setMaximized(true);
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}



