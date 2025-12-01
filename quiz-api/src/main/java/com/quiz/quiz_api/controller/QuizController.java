package com.quiz.quiz_api.controller;

import com.quiz.quiz_api.model.Quiz;
import com.quiz.quiz_api.model.QuizResponse;
import com.quiz.quiz_api.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(quizService.getCategories());
    }

    @GetMapping("/questions/{category}")
    public ResponseEntity<List<Quiz>> getQuestionsByCategory(@PathVariable String category) {
        return ResponseEntity.ok(quizService.getQuestionsByCategory(category));
    }

    @PostMapping("/submit")
    public ResponseEntity<Integer> submitQuiz(@RequestBody QuizResponse response) {
        int score = quizService.calculateScore(response);
        return ResponseEntity.ok(score);
    }
}

