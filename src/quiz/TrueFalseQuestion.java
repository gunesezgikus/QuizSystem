package quiz;

public class TrueFalseQuestion extends AbstractQuestion {

    private boolean correctAnswer;

    public TrueFalseQuestion(String text, int points, boolean correctAnswer) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(Object userResponse) {
        if (userResponse == null) return false;

        if (userResponse instanceof Boolean b) {
            return b == correctAnswer;
        }

        if (userResponse instanceof String s) {
            return Boolean.parseBoolean(s.trim()) == correctAnswer;
        }
        return false;
    }
}
