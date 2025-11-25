package quiz;

import java.util.List;

public interface IQuiz<T extends IQuestion> {
    String getTitle();

    void addQuestion(T question);

    List<T> getQuestions();

    int calculateScore();
}
