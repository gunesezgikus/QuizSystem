package quiz.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import quiz.AbstractQuestion;
import quiz.MultipleChoiceQuestion;
import quiz.Quiz;
import quiz.TrueFalseQuestion;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonQuizHandlerTest {

    @TempDir
    Path tempDir;

    @Test
    void testExportAndImport() throws IOException {
        JsonQuizHandler handler = new JsonQuizHandler();
        File file = tempDir.resolve("quizzes.json").toFile();

        Quiz<AbstractQuestion> quiz = new Quiz<>("Test Quiz");
        quiz.addQuestion(new TrueFalseQuestion("TF Question", 5, true));
        quiz.addQuestion(new MultipleChoiceQuestion("MC Question", 10, List.of("A", "B"), "A"));

        List<Quiz<AbstractQuestion>> quizzes = List.of(quiz);

        handler.exportQuizzes(quizzes, file);

        assertTrue(file.exists());

        List<Quiz<AbstractQuestion>> imported = handler.importQuizzes(file);
        assertEquals(1, imported.size());
        assertEquals("Test Quiz", imported.get(0).getTitle());
        assertEquals(2, imported.get(0).getQuestions().size());
        assertTrue(imported.get(0).getQuestions().get(0) instanceof TrueFalseQuestion);
        assertTrue(imported.get(0).getQuestions().get(1) instanceof MultipleChoiceQuestion);
    }
}
