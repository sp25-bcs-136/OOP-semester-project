package com.SP25bcs136.project;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;
import java.util.Objects;

public class ResultScreen {
    private Scene scene;

    public ResultScreen(Stage stage, CareerCounselingSystem system) {
        TestService testService = system.getTestService();
        FieldType topField = testService.getTopRecommendation();

        // ---- Background Image ----
        ImageView bgView = new ImageView(
                new Image(Objects.requireNonNull(getClass().getResource("/images/background3.jpg")).toExternalForm())
        );
        bgView.setPreserveRatio(false);
        bgView.setSmooth(true);
        bgView.fitWidthProperty().bind(stage.widthProperty());
        bgView.fitHeightProperty().bind(stage.heightProperty());

        // ---- Labels ----
        Label title = new Label("Career Recommendation Result");
        title.getStyleClass().add("result-title");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setAlignment(Pos.CENTER);
        title.setMaxWidth(Double.MAX_VALUE);
        title.setStyle("-fx-text-fill: white; -fx-effect: dropshadow(gaussian, black, 4, 0.5, 2, 2);");

        Label fieldName = new Label(topField.name());
        fieldName.getStyleClass().add("field-name");
        fieldName.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 48));
        fieldName.setAlignment(Pos.CENTER);
        fieldName.setMaxWidth(Double.MAX_VALUE);
        fieldName.setStyle("-fx-text-fill: gold; -fx-effect: dropshadow(gaussian, black, 6, 0.7, 3, 3);");

        // ---- Finish Button ----
        Button finishBtn = new Button("Finish");
        finishBtn.getStyleClass().add("primary-btn");
        finishBtn.setOnAction(e -> stage.close());

        // ---- Content VBox ----
        VBox content = new VBox(30, title, fieldName, finishBtn);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));
        content.setMaxWidth(600);
        content.setStyle("-fx-background-color: transparent;"); // <-- completely transparent

        // ---- Root StackPane ----
        StackPane root = new StackPane(bgView, content);
        root.setPrefSize(900, 600);

        // ---- Scene ----
        this.scene = new Scene(root);
        this.scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()
        );

        // ---- Stage Setup ----
        stage.setScene(this.scene);
        stage.setMaximized(true);
        stage.setResizable(true);
        stage.show();
    }

    public Scene getScene() {
        return scene;



    }
}





