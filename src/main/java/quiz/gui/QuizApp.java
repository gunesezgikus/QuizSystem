package quiz.gui;

import javafx.application.Application;
import javafx.application.Platform; //manages lifecycle operations(create,use,update,destroy)
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import quiz.*;
import quiz.service.QuizService;

import java.util.List;

public class QuizApp extends Application {

    private ConfigurableApplicationContext applicationContext;
    private QuizService quizService;

    private Stage primaryStage;
    private Quiz<AbstractQuestion> currentQuiz;
    private int currentQuestionIndex = 0;
    private int currentScore = 0;

    @Override
    public void init() {
        // database connections established, settings are loaded, all beans are created
        applicationContext = new SpringApplicationBuilder(QuizSystemApplication.class).run();
        quizService = applicationContext.getBean(QuizService.class);
    }

    @Override
    public void stop() {
        applicationContext.close();
        Platform.exit();
    }

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Quiz System");
        showSelectionView();
    }

    // --- VIEW: SELECTION ---
    public void showSelectionView() {
        VBox view = new VBox(20);
        view.setPadding(new Insets(20));
        view.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Available Quizzes");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox quizList = new VBox(10);
        quizList.setAlignment(Pos.CENTER);

        List<Quiz<AbstractQuestion>> quizzes = quizService.getAllQuizzes();

        if (quizzes.isEmpty()) {
            quizList.getChildren().add(new Label("No quizzes found."));
        } else {
            for (Quiz<AbstractQuestion> quiz : quizzes) {
                VBox quizRow = new VBox(5);
                quizRow.setAlignment(Pos.CENTER);
                quizRow.setStyle(
                        "-fx-border-color: #cccccc; -fx-border-radius: 5px; -fx-padding: 10px; -fx-background-color: #f9f9f9;");
                quizRow.setMaxWidth(400);

                Label nameLabel = new Label(quiz.getTitle());
                nameLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

                Label descLabel = new Label(quiz.getDescription() != null ? quiz.getDescription() : "No description");
                descLabel.setWrapText(true);

                Button startButton = new Button("Start Quiz");
                startButton.setStyle("-fx-font-size: 14px; -fx-background-color: #4CAF50; -fx-text-fill: white;");
                startButton.setOnAction(e -> loadAndStartQuiz(quiz));

                quizRow.getChildren().addAll(nameLabel, descLabel, startButton);
                quizList.getChildren().add(quizRow);
            }
        }

        ScrollPane scrollPane = new ScrollPane(quizList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        view.getChildren().addAll(titleLabel, scrollPane);

        primaryStage.setScene(new Scene(view, 600, 500));
        primaryStage.show();
    }

    private void loadAndStartQuiz(Quiz<AbstractQuestion> quiz) {
        this.currentQuiz = quiz;
        if (currentQuiz != null && !currentQuiz.getQuestions().isEmpty()) {
            currentQuestionIndex = 0;
            currentScore = 0;
            showQuestionView();
        } else {
            showError("Quiz is empty.");
        }
    }

    // --- VIEW: QUESTION ---
    private void showQuestionView() {
        if (currentQuestionIndex >= currentQuiz.getQuestions().size()) {
            showResultView();
            return;
        }

        AbstractQuestion q = currentQuiz.getQuestions().get(currentQuestionIndex);

        VBox view = new VBox(20);
        view.setPadding(new Insets(20));
        view.setAlignment(Pos.CENTER_LEFT);

        Label questionLabel = new Label((currentQuestionIndex + 1) + ". " + q.getText());
        questionLabel.setWrapText(true);
        questionLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox optionsBox = new VBox(10);
        ToggleGroup toggleGroup = new ToggleGroup();

        if (q instanceof MultipleChoiceQuestion mcq) {
            for (String option : mcq.getOptions()) {
                RadioButton rb = new RadioButton(option);
                rb.setToggleGroup(toggleGroup);
                rb.setUserData(option);
                optionsBox.getChildren().add(rb);
            }
        } else if (q instanceof TrueFalseQuestion) {
            RadioButton trueRb = new RadioButton("True");
            trueRb.setToggleGroup(toggleGroup);
            trueRb.setUserData("true");

            RadioButton falseRb = new RadioButton("False");
            falseRb.setToggleGroup(toggleGroup);
            falseRb.setUserData("false");

            optionsBox.getChildren().addAll(trueRb, falseRb);
        }

        Button nextButton = new Button("Next");
        nextButton.setOnAction(e -> {
            RadioButton selected = (RadioButton) toggleGroup.getSelectedToggle();
            if (selected == null) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please select an answer.");
                alert.showAndWait();
                return;
            }

            String answer = (String) selected.getUserData();
            boolean isCorrect = false;
            if (q instanceof TrueFalseQuestion) {
                isCorrect = q.checkAnswer(Boolean.parseBoolean(answer));
            } else {
                isCorrect = q.checkAnswer(answer);
            }

            if (isCorrect) {
                currentScore += q.getPoints();
            }
            currentQuestionIndex++;
            showQuestionView();
        });

        view.getChildren().addAll(questionLabel, optionsBox, nextButton);
        primaryStage.setScene(new Scene(view, 600, 400));
    }

    // --- VIEW: RESULT ---
    private void showResultView() {
        VBox view = new VBox(20);
        view.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Quiz Finished!");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label scoreLabel = new Label("Your Score: " + currentScore + " / " + currentQuiz.calculateScore());
        scoreLabel.setStyle("-fx-font-size: 18px;");

        Button menuButton = new Button("Back to Menu");
        menuButton.setOnAction(e -> showSelectionView());

        view.getChildren().addAll(titleLabel, scoreLabel, menuButton);
        primaryStage.setScene(new Scene(view, 600, 400));
    }

    private void showError(String message) {
        // StackPane aligns objects to the center by default, it makes alignment easier.
        StackPane root = new StackPane();
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);

        box.getChildren().add(new Label(message));

        Button backButton = new Button("Back to Menu");
        backButton.setOnAction(e -> showSelectionView());
        box.getChildren().add(backButton);

        root.getChildren().add(box);
        primaryStage.setScene(new Scene(root, 400, 200));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
