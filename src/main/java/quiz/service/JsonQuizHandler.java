package quiz.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import quiz.AbstractQuestion;
import quiz.Quiz;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class JsonQuizHandler {

    private final ObjectMapper objectMapper;

    public JsonQuizHandler() {
        this.objectMapper = new ObjectMapper();
    }

    public void exportQuizzes(List<Quiz<AbstractQuestion>> quizzes, File file) throws IOException {
        objectMapper.writeValue(file, quizzes);
    }

    public List<Quiz<AbstractQuestion>> importQuizzes(File file) throws IOException {
        return objectMapper.readValue(file, new TypeReference<List<Quiz<AbstractQuestion>>>() {
        });
    }
}
