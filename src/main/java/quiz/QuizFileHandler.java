package quiz;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class QuizFileHandler {

    private static ObjectMapper mapper = new ObjectMapper();

    // Saves the quiz object in JSON format
    public static <T extends IQuestion> void saveQuiz(QuizImpl<T> quiz, String filename) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), quiz);
            System.out.println("✅ Quiz saved to " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Reads the JSON, converts it to a QuizImpl object
    public static <T extends IQuestion> QuizImpl<T> loadQuiz(String filename,
            com.fasterxml.jackson.core.type.TypeReference<QuizImpl<T>> typeRef) {
        try {
            return mapper.readValue(new File(filename), typeRef);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
