package quiz;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import quiz.gui.QuizApp;

@SpringBootApplication
public class QuizSystemApplication {
    public static void main(String[] args) {
        Application.launch(QuizApp.class, args); 
    }
}
