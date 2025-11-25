package quiz;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("TRUE_FALSE")
public class TrueFalseQuestion extends AbstractQuestion {

    private boolean correctAnswer;

    public TrueFalseQuestion() {
    }

    public TrueFalseQuestion(String text, int points, boolean correctAnswer) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(boolean correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(Object userResponse) {
        if (userResponse == null)
            return false;

        if (userResponse instanceof Boolean b) {
            return b == correctAnswer;
        }

        if (userResponse instanceof String s) {
            String trimmed = s.trim().toLowerCase();
            if (trimmed.equals("true") || trimmed.equals("false")) {
                return Boolean.parseBoolean(trimmed) == correctAnswer;
            } else {
                return false;
            }
        }

        return false;
    }
}
