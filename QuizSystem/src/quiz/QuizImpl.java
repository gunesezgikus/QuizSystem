package quiz;

import java.util.ArrayList;
import java.util.List;

public class QuizImpl implements IQuiz {

    private String title;
    private List<IQuestion> questions;

    public QuizImpl(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public void addQuestion(IQuestion question) {
        questions.add(question);
    }

    @Override
    public List<IQuestion> getQuestions() {
        return questions;
    }

    @Override
    public int calculateScore() {
        // Burayı ister Main'de istersen burada puanlama mantığı ile doldurabilirsin
        return 0;
    }
}
