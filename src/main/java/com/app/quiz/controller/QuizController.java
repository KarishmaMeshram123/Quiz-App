package com.app.quiz.controller;

import com.app.quiz.model.QuizQuestion;
import com.app.quiz.service.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // GET quiz questions
    @GetMapping("/questions")
    public List<Map<String, Object>> getQuestions() {
        return quizService.getQuestions();
    }

    // ADD question (admin)
    @PostMapping("/question")
    public String addQuestion(@RequestBody QuizQuestion question) {
        quizService.addQuestion(question);
        return "Question added successfully";
    }

    // SUBMIT quiz
    @PostMapping("/submit")
    public Map<String, Integer> submitQuiz(
            @RequestBody Map<String, Map<Integer, String>> request) {
        return quizService.submitQuiz(request.get("answers"));
    }
}

