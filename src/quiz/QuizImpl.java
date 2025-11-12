package quiz;

import java.util.ArrayList;
import java.util.List;

public class QuizImpl<T extends IQuestion> implements IQuiz<T> {

    private String title;
    private List<T> questions= new ArrayList<>();

    public QuizImpl(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void addQuestion(T question) {
        questions.add(question);
    }

    @Override
    public List<T> getQuestions() {
        return questions;
    }

    @Override
    public int calculateScore() {
        return 0;
    }
}
