package quiz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;//business logic class and should be managed by Spring
import quiz.Quiz;
import quiz.AbstractQuestion;
import quiz.repository.QuizRepository;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    // Spring create QuizRepository object automatically
    @Autowired
    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public List<Quiz<AbstractQuestion>> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Optional<Quiz<AbstractQuestion>> getQuizById(Long id) {
        return quizRepository.findById(id);
    }

    public Quiz<AbstractQuestion> saveQuiz(Quiz<AbstractQuestion> quiz) {
        return quizRepository.save(quiz);
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
}
