package com.SP25bcs136.project;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.*;
import java.util.function.Predicate;

public class TestScreen {
    private Scene scene;

    public TestScreen(Stage stage, CareerCounselingSystem system) {
        Student student = system.getLoggedInStudent();
        TestService testService = system.getTestService();
        SurveyTest survey = system.getSurveyTest();

        // ----------------- Title -----------------
        Label title = new Label("Aptitude Test");
        title.setFont(Font.font("Trebuchet MS", 46));
        title.setStyle("-fx-text-fill: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 4,0,2,2);");

        // ----------------- Questions -----------------
        VBox questionsBox = new VBox(20);
        questionsBox.setPadding(new Insets(15));
        questionsBox.setFillWidth(true);

        Map<InterestItem, ToggleGroup> answerMap = new LinkedHashMap<>();

        addCategory("Are You?", survey.getAreYou().getItems(), questionsBox, answerMap);
        addCategory("Can You?", survey.getCanYou().getItems(), questionsBox, answerMap);
        addCategory("Like To?", survey.getLikeTo().getItems(), questionsBox, answerMap);

        // ----------------- ScrollPane -----------------
        ScrollPane scrollPane = new ScrollPane(questionsBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // ----------------- Submit & Message -----------------
        Label messageLabel = new Label();
        messageLabel.setFont(Font.font("Verdana", 14));
        messageLabel.setStyle("-fx-text-fill: yellow; -fx-font-weight: bold;");

        Button submitBtn = new Button("Submit Test");
        submitBtn.getStyleClass().add("primary-btn");

        submitBtn.setOnAction(e -> {
            for (ToggleGroup tg : answerMap.values()) {
                if (tg.getSelectedToggle() == null) {
                    messageLabel.setText("Please answer all questions.");
                    return;
                }
            }

            Predicate<InterestItem> answerProvider = item ->
                    ((RadioButton) answerMap.get(item).getSelectedToggle()).getText().equals("Yes");

            testService.reset();
            testService.conductTest(student, answerProvider);
            new ResultScreen(stage, system);
        });

        VBox bottomBox = new VBox(10, submitBtn, messageLabel);
        bottomBox.setAlignment(Pos.CENTER);

        // ----------------- Background -----------------
        ImageView bgView = new ImageView(
                new Image(getClass().getResource("/images/background.jpg").toExternalForm())
        );
        bgView.setPreserveRatio(false);
        bgView.setSmooth(true);

        // ----------------- Layout -----------------
        BorderPane borderPane = new BorderPane();
        borderPane.setPadding(new Insets(20));
        borderPane.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);
        borderPane.setCenter(scrollPane);
        borderPane.setBottom(bottomBox);

        StackPane root = new StackPane(bgView, borderPane);

        bgView.fitWidthProperty().bind(root.widthProperty());
        bgView.fitHeightProperty().bind(root.heightProperty());

        // ----------------- Scene -----------------
        this.scene = new Scene(root, 1200, 800);
        this.scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/styles.css")).toExternalForm()
        );

        stage.setScene(this.scene);
        stage.setMaximized(true);
        stage.setResizable(true);
        stage.show();
    }

    private void addCategory(String heading, List<InterestItem> items, VBox container,
                             Map<InterestItem, ToggleGroup> answerMap) {

        Label label = new Label(heading);
        label.setFont(Font.font("Trebuchet MS", 22));
        label.setStyle("-fx-text-fill: #ffffff; -fx-underline: true;");
        container.getChildren().add(label);

        for (InterestItem item : items) {
            Label q = new Label(item.getQuestion());
            q.setFont(Font.font("Verdana", 16));
            q.setStyle("-fx-text-fill: #f0f0f0;");

            RadioButton yes = new RadioButton("Yes");
            RadioButton no = new RadioButton("No");
            yes.setFont(Font.font("Verdana", 14));
            no.setFont(Font.font("Verdana", 14));
            yes.setStyle("-fx-text-fill: white;");
            no.setStyle("-fx-text-fill: white;");

            ToggleGroup tg = new ToggleGroup();
            yes.setToggleGroup(tg);
            no.setToggleGroup(tg);

            HBox optionsBox = new HBox(20, yes, no);
            VBox questionBox = new VBox(5, q, optionsBox);
            container.getChildren().add(questionBox);

            answerMap.put(item, tg);
        }
    }

    public Scene getScene() {
        return scene;
    }
}















