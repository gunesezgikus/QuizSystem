package quiz;

import java.util.ArrayList;
import java.util.List;

public class QuizImpl<T extends IQuestion> implements IQuiz<T> {

    private String title;
    private List<T> questions= new ArrayList<>();

    public QuizImpl() {}

    public QuizImpl(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    @Override
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public void addQuestion(T question) {
        questions.add(question);
    }

    @Override
    public List<T> getQuestions() { return questions; }
    public void setQuestions(List<T> questions) { this.questions = questions; }

    @Override
    public int calculateScore() {
        int total = 0;
        for(IQuestion q : questions) {
            total += q.getPoints();
        }
        return total;
    }
}
