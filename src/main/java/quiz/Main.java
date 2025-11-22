package quiz;

import quiz.*;
import java.util.*;
import com.fasterxml.jackson.core.type.TypeReference;

public class Main {
    public static void main(String[] args) {

        QuizImpl<IQuestion> quiz = new QuizImpl<>("Java Basics Quiz");

        quiz.addQuestion(new TrueFalseQuestion("Java is platform independent?", 5, true));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which is an OOP principle?",
                5,
                List.of("Encapsulation", "Inheritance", "Abstraction", "All of the above"),
                "All of the above"));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which keyword defines a subclass?",
                10,
                List.of("extends", "implements", "class"),
                "extends"));
        quiz.addQuestion(new TrueFalseQuestion("Java supports multiple inheritance using classes.", 3, false));

        Scanner scanner = new Scanner(System.in);
        int totalScore = 0;

        System.out.println("===== " + quiz.getTitle() + " =====");

        // get questions in quiz then print
        for (IQuestion q : quiz.getQuestions()) {
            System.out.println("\n" + q.getText());

            if (q instanceof MultipleChoiceQuestion mcq) {
                for (String option : mcq.getOptions()) {
                    System.out.println("- " + option);
                }
            }

            System.out.print("Your answer: ");
            String userInput = scanner.nextLine();

            IAnswer<IQuestion> userAnswer = new AnswerImpl<>(q, userInput);

            if (userAnswer.isCorrect()) {
                System.out.println("✅ Correct!");
                totalScore += q.getPoints();
            } else {
                System.out.println("❌ Wrong!");
            }
        }

        System.out.println("\nYour final score: " + totalScore);

        QuizFileHandler.saveQuiz(quiz, "quiz.json");
        // Read the JSON file, convert it back to a QuizImpl object
        QuizImpl<IQuestion> loadedQuiz = QuizFileHandler.loadQuiz("quiz.json",
                new TypeReference<QuizImpl<IQuestion>>() {
                });
        System.out.println("Loaded quiz title: " + loadedQuiz.getTitle());

        scanner.close();
    }
}
