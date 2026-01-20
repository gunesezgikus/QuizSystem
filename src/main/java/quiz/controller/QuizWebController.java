package quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import quiz.AbstractQuestion;
import quiz.MultipleChoiceQuestion;
import quiz.Quiz;
import quiz.service.QuizService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/quizzes")
public class QuizWebController {

    private final QuizService quizService;

    @Autowired
    public QuizWebController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping
    public String listQuizzes(Model model) {
        model.addAttribute("quizzes", quizService.getAllQuizzes());
        return "quizzes";
    }

    @GetMapping("/{id}")
    public String showQuiz(@PathVariable Long id, Model model) {
        Quiz<AbstractQuestion> quiz = quizService.getQuizById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid quiz Id:" + id));
        model.addAttribute("quiz", quiz);
        return "quiz";
    }

    @PostMapping("/{id}/submit")
    public String submitQuiz(@PathVariable Long id, @RequestParam Map<String, String> allParams, Model model) {
        Quiz<AbstractQuestion> quiz = quizService.getQuizById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid quiz Id:" + id));

        int score = 0;
        int maxScore = quiz.calculateScore();
        List<AbstractQuestion> questions = quiz.getQuestions();

        for (int i = 0; i < questions.size(); i++) {
            AbstractQuestion q = questions.get(i);
            // The form should send parameters named "question_0", "question_1", etc.
            String submittedAnswer = allParams.get("question_" + i);

            if (submittedAnswer != null) {
                if (q.checkAnswer(submittedAnswer)) {
                    score += q.getPoints();
                }
            }
        }

        model.addAttribute("score", score);
        model.addAttribute("maxScore", maxScore);
        model.addAttribute("quizTitle", quiz.getTitle());

        return "result";
    }
}
