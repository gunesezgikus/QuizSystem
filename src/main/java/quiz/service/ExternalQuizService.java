package quiz.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import quiz.AbstractQuestion;
import quiz.Quiz;

import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class ExternalQuizService {

    private final ObjectMapper objectMapper;

    public ExternalQuizService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Async
    public CompletableFuture<List<Quiz<AbstractQuestion>>> loadExternalQuizzes() {
        return CompletableFuture.supplyAsync(() -> {
            try {
                System.out.println("Loading external quizzes from file... (Simulated Delay)");
                Thread.sleep(3000);

                // Read from classpath
                InputStream inputStream = getClass().getResourceAsStream("/quiz_data.json");
                if (inputStream == null) {
                    throw new IllegalStateException("quiz_data.json not found in resources");
                }

                List<Quiz<AbstractQuestion>> externalQuizzes = objectMapper.readValue(
                        inputStream,
                        new TypeReference<List<Quiz<AbstractQuestion>>>() {
                        });

                System.out.println("External quizzes loaded successfully from JSON.");
                return externalQuizzes;

            } catch (Exception e) {
                // Restore interrupt status if interrupted
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                throw new IllegalStateException("Failed to load external quizzes", e);
            }
        });
    }
}
