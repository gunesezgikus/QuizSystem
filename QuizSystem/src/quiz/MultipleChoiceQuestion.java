package quiz;
import java.util.*;

public class MultipleChoiceQuestion implements IQuestion {

    private String text;
    private int points;
    private List<String> options;
    private String correctAnswer;

    public MultipleChoiceQuestion(String text, int points, List<String> options, String correctAnswer) {
        this.text = text;
        this.points = points;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Interface metodlarını implement et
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
        return correctAnswer.equalsIgnoreCase(answer.getText());
    }

    // Opsiyonel getter: seçenekleri almak için
    public List<String> getOptions() {
        return options;
    }
}
