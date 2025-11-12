package quiz;

public class AnswerImpl<T extends IQuestion> implements IAnswer<T> {

    private T question;
    private Object userResponse;

    public AnswerImpl() {}

    public AnswerImpl(T question, Object userResponse) {
        this.question = question;
        this.userResponse = userResponse;
    }

    @Override
    public T getQuestion() {
        return question;
    }

    @Override
    public Object getUserResponse() {
        return userResponse;
    }

    @Override
    public boolean isCorrect() {
        return question.checkAnswer(userResponse);
    }
}
