package quiz;
import java.util.*;

public class TrueFalseQuestion implements IQuestion {

    private String text;
    private int points;
    private boolean correctAnswer;

    public TrueFalseQuestion(String text, int points, boolean correctAnswer) {
        this.text = text;
        this.points = points;
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public int getPoints() {
        return points;
    }

    @Override
    public boolean checkAnswer(IAnswer answer) {
        return Boolean.parseBoolean(answer.getText()) == correctAnswer;
    }
}
