class UserAnswer {
  final int questionId;
  final String userAnswer;

  UserAnswer({
    required this.questionId,
    required this.userAnswer,
  });

  Map<String, dynamic> toJson() {
    return {
      'questionId': questionId,
      'userAnswer': userAnswer,
    };
  }
}