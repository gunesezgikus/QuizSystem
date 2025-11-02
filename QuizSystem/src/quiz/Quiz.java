package quiz;
import java.util.*;

public class Quiz {
    private String title;
    private List<Question> questions = new ArrayList<>();

    public Quiz(String title) {
        this.title = title;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void startQuiz() {
        System.out.println("Starting quiz: " + title);
        for (Question q : questions) {
            System.out.println(q.getText());
        }
    }
}