import quiz.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Quiz oluştur
        IQuiz quiz = new QuizImpl("Java Basics Quiz");

        // Sorular oluştur
        IQuestion q1 = new MultipleChoiceQuestion(
                "Which is not an OOP principle?",
                5,
                List.of("Encapsulation", "Inheritance", "Abstraction", "All of the above"),
                "All of the above"
        );

        IQuestion q2 = new TrueFalseQuestion(
                "Java supports multiple inheritance using classes.",
                3,
                false
        );

        // add questions to the quiz
        quiz.addQuestion(q1);
        quiz.addQuestion(q2);

        // get answer from the user
        Scanner scanner = new Scanner(System.in);
        int totalScore = 0;

        for (IQuestion q : quiz.getQuestions()) {
            System.out.println("\n" + q.getText());

            // Eğer MultipleChoice ise seçenekleri göster
            if (q instanceof MultipleChoiceQuestion mcq) {
                for (String option : mcq.getOptions()) {
                    System.out.println("- " + option);
                }
            }

            System.out.print("Your answer: ");
            String userInput = scanner.nextLine();
            IAnswer userAnswer = new AnswerImpl(userInput);

            if (q.checkAnswer(userAnswer)) {
                System.out.println("✅ Correct!");
                totalScore += q.getPoints();
            } else {
                System.out.println("❌ Wrong!");
            }
        }

        System.out.println("\nYour final score: " + totalScore);
        scanner.close();
    }
}

