package quiz;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Quiz<T extends IQuestion> implements IQuiz<T> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(targetEntity = AbstractQuestion.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<T> questions = new ArrayList<>();

    public Quiz() {
    }

    public Quiz(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public void addQuestion(T question) {
        questions.add(question);
    }

    @Override
    public List<T> getQuestions() {
        return questions;
    }

    public void setQuestions(List<T> questions) {
        this.questions = questions;
    }

    @Override
    public int calculateScore() {
        int total = 0;
        for (T q : questions) {
            total += q.getPoints();
        }
        return total;
    }
}
