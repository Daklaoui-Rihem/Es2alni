import 'package:flutter/material.dart';
import '../models/quiz.dart';
import '../models/user_answer.dart';
import '../services/api_service.dart';
import '../widgets/option_button.dart';
import 'result_screen.dart';

class QuizScreen extends StatefulWidget {
  final String category;
  const QuizScreen({Key? key, required this.category}) : super(key: key);

  @override
  State<QuizScreen> createState() => _QuizScreenState();
}

class _QuizScreenState extends State<QuizScreen> {
  late Future<List<Quiz>> quizzes;
  int currentIndex = 0;
  final Map<int, String> userAnswers = {};

  @override
  void initState() {
    super.initState();
    quizzes = ApiService.fetchQuestionsByCategory(widget.category);
  }

  void selectAnswer(String answer) {
    setState(() {
      userAnswers[currentIndex] = answer;
    });
  }

  void nextQuestion() {
    if (currentIndex < 9) {
      setState(() => currentIndex++);
    }
  }

  void previousQuestion() {
    if (currentIndex > 0) {
      setState(() => currentIndex--);
    }
  }

  void submitQuiz(List<Quiz> quizzes) {
    List<UserAnswer> answers = [];
    for (int i = 0; i < quizzes.length; i++) {
      answers.add(
        UserAnswer(
          questionId: quizzes[i].id,
          userAnswer: userAnswers[i] ?? '',
        ),
      );
    }

    ApiService.submitQuiz(answers).then((score) {
      Navigator.push(
        context,
        MaterialPageRoute(
          builder: (context) => ResultScreen(
            score: score,
            totalQuestions: quizzes.length,
          ),
        ),
      );
    }).catchError((error) {
      ScaffoldMessenger.of(context).showSnackBar(
        SnackBar(content: Text('Error submitting quiz: $error')),
      );
    });
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: Text('${widget.category} Quiz'),
        centerTitle: true,
      ),
      body: FutureBuilder<List<Quiz>>(
        future: quizzes,
        builder: (context, snapshot) {
          if (snapshot.connectionState == ConnectionState.waiting) {
            return const Center(child: CircularProgressIndicator());
          } else if (snapshot.hasError) {
            return Center(child: Text('Error: ${snapshot.error}'));
          } else if (!snapshot.hasData || snapshot.data!.isEmpty) {
            return const Center(child: Text('No quizzes found'));
          }

          List<Quiz> quizList = snapshot.data!;
          Quiz current = quizList[currentIndex];

          return Padding(
            padding: const EdgeInsets.all(16.0),
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: [
                LinearProgressIndicator(
                  value: (currentIndex + 1) / 10,
                  minHeight: 8,
                ),
                const SizedBox(height: 16),
                Text(
                  'Question ${currentIndex + 1}/10',
                  style: const TextStyle(
                    fontSize: 18,
                    fontWeight: FontWeight.bold,
                    color: Colors.blue,
                  ),
                ),
                const SizedBox(height: 16),
                Text(
                  current.question,
                  style: const TextStyle(
                    fontSize: 16,
                    fontWeight: FontWeight.w500,
                  ),
                ),
                const SizedBox(height: 24),
                OptionButton(
                  option: 'A',
                  text: current.optionA,
                  isSelected: userAnswers[currentIndex] == 'A',
                  onTap: () => selectAnswer('A'),
                ),
                OptionButton(
                  option: 'B',
                  text: current.optionB,
                  isSelected: userAnswers[currentIndex] == 'B',
                  onTap: () => selectAnswer('B'),
                ),
                OptionButton(
                  option: 'C',
                  text: current.optionC,
                  isSelected: userAnswers[currentIndex] == 'C',
                  onTap: () => selectAnswer('C'),
                ),
                OptionButton(
                  option: 'D',
                  text: current.optionD,
                  isSelected: userAnswers[currentIndex] == 'D',
                  onTap: () => selectAnswer('D'),
                ),
                const Spacer(),
                Row(
                  mainAxisAlignment: MainAxisAlignment.spaceBetween,
                  children: [
                    ElevatedButton.icon(
                      onPressed: currentIndex > 0 ? previousQuestion : null,
                      icon: const Icon(Icons.arrow_back),
                      label: const Text('Previous'),
                    ),
                    if (currentIndex == 9)
                      ElevatedButton.icon(
                        onPressed: () => submitQuiz(quizList),
                        icon: const Icon(Icons.check),
                        label: const Text('Submit'),
                        style: ElevatedButton.styleFrom(
                          backgroundColor: Colors.green,
                          foregroundColor: Colors.white,
                        ),
                      )
                    else
                      ElevatedButton.icon(
                        onPressed: nextQuestion,
                        icon: const Icon(Icons.arrow_forward),
                        label: const Text('Next'),
                      ),
                  ],
                ),
              ],
            ),
          );
        },
      ),
    );
  }
}