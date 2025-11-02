package quiz;

public class AnswerImpl implements IAnswer {
    private String text;

    public AnswerImpl(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return text;
    }
}