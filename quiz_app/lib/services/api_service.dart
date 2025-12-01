// lib/services/api_service.dart
import 'package:http/http.dart' as http;
import 'dart:convert';
import '../models/quiz.dart';
import '../models/user_answer.dart';

class ApiService {
  static const String baseUrl = 'http://10.0.2.2:8080/api/quiz';
  // For physical device, replace with your PC IP: http://YOUR_IP:8080/api/quiz
  // For iOS simulator: http://localhost:8080/api/quiz

  /// Fetch all categories from backend
  static Future<List<String>> fetchCategories() async {
    try {
      final response = await http.get(
        Uri.parse('$baseUrl/categories'),
        headers: {'Content-Type': 'application/json'},
      );

      if (response.statusCode == 200) {
        List<dynamic> data = jsonDecode(response.body);
        return data.cast<String>();
      } else {
        throw Exception(
            'Failed to load categories. Status code: ${response.statusCode}');
      }
    } catch (e) {
      print('Error fetching categories: $e');
      rethrow;
    }
  }

  /// Fetch questions for a specific category
  static Future<List<Quiz>> fetchQuestionsByCategory(String category) async {
    try {
      final encodedCategory = Uri.encodeComponent(category);
      final response = await http.get(
        Uri.parse('$baseUrl/questions/$encodedCategory'),
        headers: {'Content-Type': 'application/json'},
      );

      if (response.statusCode == 200) {
        List<dynamic> data = jsonDecode(response.body);
        return data.map((q) => Quiz.fromJson(q)).toList();
      } else {
        throw Exception(
            'Failed to load questions. Status code: ${response.statusCode}');
      }
    } catch (e) {
      print('Error fetching questions: $e');
      rethrow;
    }
  }

  /// Submit quiz answers and get score
  static Future<int> submitQuiz(List<UserAnswer> answers) async {
    try {
      final body = jsonEncode({
        'answers': answers.map((a) => a.toJson()).toList(),
      });

      print('Submitting quiz with body: $body');

      final response = await http.post(
        Uri.parse('$baseUrl/submit'),
        headers: {'Content-Type': 'application/json'},
        body: body,
      );

      if (response.statusCode == 200) {
        int score = int.parse(response.body);
        return score;
      } else {
        throw Exception(
            'Failed to submit quiz. Status code: ${response.statusCode}');
      }
    } catch (e) {
      print('Error submitting quiz: $e');
      rethrow;
    }
  }
}