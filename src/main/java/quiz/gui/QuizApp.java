package quiz.gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import quiz.*;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;

public class QuizApp extends Application {

    private Stage primaryStage;
    private QuizImpl<IQuestion> currentQuiz;
    private int currentQuestionIndex = 0;
    private int currentScore = 0;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Quiz System");
        showSelectionView();
    }

    // ---------------------- UTILS ----------------------

    private VBox createVBox(int spacing, Pos alignment) {
        VBox v = new VBox(spacing);
        v.setAlignment(alignment);
        v.setPadding(new Insets(20));
        return v;
    }

    private void setScene(StackPane root, int w, int h) {
        primaryStage.setScene(new Scene(root, w, h));
        primaryStage.show();
    }

    private void setScene(VBox view, int w, int h) {
        primaryStage.setScene(new Scene(view, w, h));
        primaryStage.show();
    }

    // ---------------------- VIEW: QUIZ SELECTION ----------------------

    public void showSelectionView() {
        VBox view = createVBox(20, Pos.CENTER);

        Label titleLabel = new Label("Select a Quiz");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox quizList = createVBox(10, Pos.CENTER);

        File[] files = new File(".")
                .listFiles((d, n) -> n.toLowerCase().endsWith(".json"));

        if (files == null || files.length == 0) {
            quizList.getChildren().add(new Label("No quizzes found (.json files)."));
        } else {
            for (File file : files) {
                QuizImpl<IQuestion> tempQuiz = QuizFileHandler.loadQuiz(
                        file.getName(),
                        new TypeReference<QuizImpl<IQuestion>>() {}
                );

                String displayName = (tempQuiz != null) ? tempQuiz.getTitle() : file.getName().replace(".json", "");

                Button quizButton = new Button(displayName);
                quizButton.setStyle("-fx-font-size: 16px; -fx-min-width: 200px;");
                quizButton.setOnAction(e -> loadAndStartQuiz(file.getName()));
                quizList.getChildren().add(quizButton);
            }

        }

        ScrollPane scrollPane = new ScrollPane(quizList);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);

        view.getChildren().addAll(titleLabel, scrollPane);
        setScene(view, 600, 400);
    }

    // ---------------------- LOAD QUIZ ----------------------

    private void loadAndStartQuiz(String filename) {
        File file = new File(filename);

        if (!file.exists()) {
            showError("File not found: " + filename);
            return;
        }

        currentQuiz = QuizFileHandler.loadQuiz(
                filename,
                new TypeReference<QuizImpl<IQuestion>>() {}
        );

        if (currentQuiz == null || currentQuiz.getQuestions().isEmpty()) {
            showError("Quiz is empty or could not be loaded.");
            return;
        }

        currentScore = 0;
        currentQuestionIndex = 0;
        showQuestionView();
    }

    // ---------------------- VIEW: QUESTION ----------------------

    private void showQuestionView() {
        if (currentQuestionIndex >= currentQuiz.getQuestions().size()) {
            showResultView();
            return;
        }

        IQuestion q = currentQuiz.getQuestions().get(currentQuestionIndex);

        VBox view = createVBox(20, Pos.CENTER_LEFT);

        Label questionLabel = new Label((currentQuestionIndex + 1) + ". " + q.getText());
        questionLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        questionLabel.setWrapText(true);

        VBox optionsBox = new VBox(10);
        ToggleGroup toggleGroup = new ToggleGroup();

        if (q instanceof MultipleChoiceQuestion mcq) {
            mcq.getOptions().forEach(option -> {
                RadioButton rb = new RadioButton(option);
                rb.setToggleGroup(toggleGroup);
                rb.setUserData(option);
                optionsBox.getChildren().add(rb);
            });
        } else { // True/False
            RadioButton trueRb = new RadioButton("True");
            RadioButton falseRb = new RadioButton("False");
            trueRb.setToggleGroup(toggleGroup);
            falseRb.setToggleGroup(toggleGroup);
            trueRb.setUserData("true");
            falseRb.setUserData("false");
            optionsBox.getChildren().addAll(trueRb, falseRb);
        }

        Button nextButton = new Button("Next");
        nextButton.setOnAction(e -> {
            RadioButton selected = (RadioButton) toggleGroup.getSelectedToggle();
            if (selected == null) {
                new Alert(Alert.AlertType.WARNING, "Please select an answer.").showAndWait();
                return;
            }

            String answer = (String) selected.getUserData();
            boolean isCorrect = q instanceof TrueFalseQuestion
                    ? q.checkAnswer(Boolean.parseBoolean(answer))
                    : q.checkAnswer(answer);

            if (isCorrect) currentScore += q.getPoints();

            currentQuestionIndex++;
            showQuestionView();
        });

        view.getChildren().addAll(questionLabel, optionsBox, nextButton);
        setScene(view, 600, 400);
    }

    // ---------------------- VIEW: RESULT ----------------------

    private void showResultView() {
        VBox view = createVBox(20, Pos.CENTER);

        Label title = new Label("Quiz Finished!");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label score = new Label("Your Score: " + currentScore + " / " + currentQuiz.calculateScore());
        score.setStyle("-fx-font-size: 18px;");

        Button menuButton = new Button("Back to Menu");
        menuButton.setOnAction(e -> showSelectionView());

        view.getChildren().addAll(title, score, menuButton);
        setScene(view, 600, 400);
    }

    // ---------------------- VIEW: ERROR ----------------------

    private void showError(String message) {
        VBox box = createVBox(10, Pos.CENTER);
        box.getChildren().add(new Label(message));

        Button backButton = new Button("Back to Menu");
        backButton.setOnAction(e -> showSelectionView());
        box.getChildren().add(backButton);

        setScene(new StackPane(box), 400, 200);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
