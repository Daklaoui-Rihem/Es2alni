import 'package:quiz_app/models/user_answer.dart';

class QuizResponse {
  final List<UserAnswer> answers;

  QuizResponse({required this.answers});

  Map<String, dynamic> toJson() {
    return {
      'answers': answers.map((a) => a.toJson()).toList(),
    };
  }
}