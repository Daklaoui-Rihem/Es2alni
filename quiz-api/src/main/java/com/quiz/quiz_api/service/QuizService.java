package com.quiz.quiz_api.service;

import com.quiz.quiz_api.model.Quiz;
import com.quiz.quiz_api.model.QuizResponse;
import com.quiz.quiz_api.model.UserAnswer;
import com.quiz.quiz_api.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    public List<String> getCategories() {
        return quizRepository.findAllCategories();
    }

    public List<Quiz> getQuestionsByCategory(String category) {
        List<Quiz> quizzes = quizRepository.findByCategory(category);
        return quizzes.size() >= 10 ? quizzes.subList(0, 10) : quizzes;
    }

    public int calculateScore(QuizResponse response) {
        int score = 0;
        for (UserAnswer answer : response.getAnswers()) {
            Quiz quiz = quizRepository.findById(answer.getQuestionId()).orElse(null);
            if (quiz != null && quiz.getCorrectAnswer().equals(answer.getUserAnswer())) {
                score++;
            }
        }
        return score;
    }
}
