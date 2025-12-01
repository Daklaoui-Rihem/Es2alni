package com.quiz.quiz_api.model;

import java.util.List;

public class QuizResponse {
    private List<UserAnswer> answers;

    public QuizResponse() {}
    public QuizResponse(List<UserAnswer> answers) {
        this.answers = answers;
    }

    public List<UserAnswer> getAnswers() { return answers; }
    public void setAnswers(List<UserAnswer> answers) { this.answers = answers; }
}

