package quiz.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import quiz.Quiz;
import quiz.AbstractQuestion;

@Repository
public interface QuizRepository extends JpaRepository<Quiz<AbstractQuestion>, Long> {
}
