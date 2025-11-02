package quiz;

public interface IQuestion {
    String getText();
    int getPoints();
    boolean checkAnswer(IAnswer answer);
}
