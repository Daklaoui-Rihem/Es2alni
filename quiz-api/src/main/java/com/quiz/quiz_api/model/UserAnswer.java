package com.quiz.quiz_api.model;

public class UserAnswer {
    private Long questionId;
    private String userAnswer;

    public UserAnswer() {}
    public UserAnswer(Long questionId, String userAnswer) {
        this.questionId = questionId;
        this.userAnswer = userAnswer;
    }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getUserAnswer() { return userAnswer; }
    public void setUserAnswer(String userAnswer) { this.userAnswer = userAnswer; }
}
