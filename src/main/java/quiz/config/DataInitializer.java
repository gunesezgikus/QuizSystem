package quiz.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import quiz.AbstractQuestion;
import quiz.MultipleChoiceQuestion;
import quiz.Quiz;
import quiz.TrueFalseQuestion;
import quiz.service.QuizService;

import java.util.List;

@Configuration
public class DataInitializer {

    // create a default quiz on startup if the database is empty
    @Bean
    CommandLineRunner initDatabase(QuizService quizService) {
        return args -> {
            if (quizService.getAllQuizzes().isEmpty()) {
                Quiz<AbstractQuestion> quiz = new Quiz<>("Default System Quiz");
                quiz.addQuestion(new TrueFalseQuestion("Java is an object-oriented language.", 10, true));
                quiz.addQuestion(new MultipleChoiceQuestion(
                        "What is the size of int in Java?",
                        10,
                        List.of("16 bit", "32 bit", "64 bit", "8 bit"),
                        "32 bit"));

                quizService.saveQuiz(quiz);
                System.out.println("Default quiz created.");
            }
        };
    }
}
