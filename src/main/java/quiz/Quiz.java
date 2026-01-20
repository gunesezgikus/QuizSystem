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
    private String description;

    @OneToMany(targetEntity = AbstractQuestion.class, cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "quiz_id") // determines the question belongs to which quiz
    private List<T> questions = new ArrayList<>();

    public Quiz() {
    }

    public Quiz(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    public Quiz(String title, String description) {
        this.title = title;
        this.description = description;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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
