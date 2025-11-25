package quiz.gui;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import quiz.*;
import quiz.service.QuizService;
import quiz.QuizSystemApplication;

import java.util.List;

public class QuizApp extends Application {

    private ConfigurableApplicationContext applicationContext;
    private QuizService quizService;
    private quiz.service.JsonQuizHandler jsonQuizHandler;

    private Stage primaryStage;
    private Quiz<AbstractQuestion> currentQuiz;
    private int currentQuestionIndex = 0;
    private int currentScore = 0;

    @Override
    public void init() {
        applicationContext = new SpringApplicationBuilder(QuizSystemApplication.class).run();
        quizService = applicationContext.getBean(QuizService.class);
        jsonQuizHandler = applicationContext.getBean(quiz.service.JsonQuizHandler.class);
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

        Label titleLabel = new Label("Select a Quiz");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        VBox quizList = new VBox(10);
        quizList.setAlignment(Pos.CENTER);

        List<Quiz<AbstractQuestion>> quizzes = quizService.getAllQuizzes();

        if (quizzes.isEmpty()) {
            quizList.getChildren().add(new Label("No quizzes found in database."));
            // Optional: Add a button to create dummy data for testing
            Button createDataBtn = new Button("Create Demo Quiz");
            createDataBtn.setOnAction(e -> createDemoData());
            quizList.getChildren().add(createDataBtn);
        } else {
            for (Quiz<AbstractQuestion> quiz : quizzes) {
                Button quizButton = new Button(quiz.getTitle());
                quizButton.setStyle("-fx-font-size: 16px; -fx-min-width: 200px;");
                quizButton.setOnAction(e -> loadAndStartQuiz(quiz));
                quizList.getChildren().add(quizButton);
            }
        }

        ScrollPane scrollPane = new ScrollPane(quizList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        view.getChildren().addAll(titleLabel, scrollPane);

        // Import/Export Buttons
        HBox ioBox = new HBox(10);
        ioBox.setAlignment(Pos.CENTER);

        Button exportBtn = new Button("Export to JSON");
        exportBtn.setOnAction(e -> exportData());

        Button importBtn = new Button("Import from JSON");
        importBtn.setOnAction(e -> importData());

        ioBox.getChildren().addAll(exportBtn, importBtn);
        view.getChildren().add(ioBox);

        primaryStage.setScene(new Scene(view, 600, 500));
        primaryStage.show();
    }

    private void exportData() {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Export Quizzes");
        fileChooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("JSON Files", "*.json"));
        java.io.File file = fileChooser.showSaveDialog(primaryStage);
        if (file != null) {
            try {
                jsonQuizHandler.exportQuizzes(quizService.getAllQuizzes(), file);
                new Alert(Alert.AlertType.INFORMATION, "Export Successful!").showAndWait();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Export Failed: " + ex.getMessage()).showAndWait();
            }
        }
    }

    private void importData() {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Import Quizzes");
        fileChooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("JSON Files", "*.json"));
        java.io.File file = fileChooser.showOpenDialog(primaryStage);
        if (file != null) {
            try {
                List<Quiz<AbstractQuestion>> quizzes = jsonQuizHandler.importQuizzes(file);
                for (Quiz<AbstractQuestion> q : quizzes) {
                    // Reset IDs to ensure they are treated as new entities
                    q.setId(null);
                    for (AbstractQuestion aq : q.getQuestions()) {
                        aq.setId(null);
                    }
                    quizService.saveQuiz(q);
                }
                showSelectionView(); // Refresh
                new Alert(Alert.AlertType.INFORMATION, "Import Successful!").showAndWait();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Import Failed: " + ex.getMessage()).showAndWait();
            }
        }
    }

    private void createDemoData() {
        Quiz<AbstractQuestion> quiz = new Quiz<>("Java Demo Quiz");
        quiz.addQuestion(
                new TrueFalseQuestion("Spring Boot makes it easy to create stand-alone applications.", 10, true));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which annotation is used to mark a class as a Service?",
                10,
                List.of("@Controller", "@Service", "@Repository", "@Component"),
                "@Service"));

        quizService.saveQuiz(quiz);
        showSelectionView(); // Refresh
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

    // --- VIEW: ERROR ---
    private void showError(String message) {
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
