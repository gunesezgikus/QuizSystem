package quiz;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;

import java.util.*;

@Entity
@DiscriminatorValue("MULTIPLE_CHOICE")
public class MultipleChoiceQuestion extends AbstractQuestion {

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> options;
    private String correctAnswer;

    public MultipleChoiceQuestion() {
    }

    public MultipleChoiceQuestion(String text, int points, List<String> options, String correctAnswer) {
        super(text, points);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(Object userResponse) {
        if (userResponse == null)
            return false;

        if (userResponse instanceof String s) {
            return correctAnswer.equalsIgnoreCase(s.trim());
        }

        return false;
    }
}
