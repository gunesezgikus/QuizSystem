package quiz;
import java.util.*;

public class MultipleChoiceQuestion extends AbstractQuestion{

    private List<String> options;
    private String correctAnswer;

    public MultipleChoiceQuestion(String text, int points, List<String> options, String correctAnswer) {
        super(text,points);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }



    @Override
    public boolean checkAnswer(Object userResponse) {
        if (userResponse == null) return false;

        if (userResponse instanceof String s) {
            return correctAnswer.equalsIgnoreCase(s.trim());
        }

        if (userResponse instanceof String s) {
            return correctAnswer.equalsIgnoreCase(s.trim());
        }

        return false;
    }

    public List<String> getOptions() {
        return options;
    }
}
