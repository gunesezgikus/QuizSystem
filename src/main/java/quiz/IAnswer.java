package quiz;

public interface IAnswer<T extends IQuestion> {
    T getQuestion();

    Object getUserResponse();

    boolean isCorrect();
}
