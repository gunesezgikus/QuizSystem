package quiz;
import java.util.*;

public interface IQuiz {
    String getTitle();
    void addQuestion(IQuestion question);
    List<IQuestion> getQuestions();
    int calculateScore();
}
