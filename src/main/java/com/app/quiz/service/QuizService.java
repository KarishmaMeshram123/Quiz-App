package com.app.quiz.service;

import com.app.quiz.model.QuizQuestion;
import com.app.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    // GET QUESTIONS (NO correct answer)
    public List<Map<String, Object>> getQuestions() {
        List<Map<String, Object>> response = new ArrayList<>();

        for (QuizQuestion q : quizRepository.findAll()) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", q.getId());
            map.put("question", q.getQuestion());
            map.put("options", List.of(
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD()
            ));
            response.add(map);
        }
        return response;
    }

    // SUBMIT QUIZ
    public Map<String, Integer> submitQuiz(Map<Integer, String> answers) {
        int score = 0;

        for (Integer id : answers.keySet()) {
            QuizQuestion q = quizRepository.findById(id);
            if (q.getCorrectOption().equalsIgnoreCase(answers.get(id))) {
                score++;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", answers.size());
        return result;
    }

    public void addQuestion(QuizQuestion q) {
        quizRepository.save(q);
    }
}

