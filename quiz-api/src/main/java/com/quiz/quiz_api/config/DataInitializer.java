package com.quiz.quiz_api.config;

import com.quiz.quiz_api.model.Quiz;
import com.quiz.quiz_api.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private QuizRepository quizRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (quizRepository.count() > 0) {
            return;
        }

        // General Knowledge Questions
        quizRepository.save(new Quiz("General Knowledge", "What is the capital of France?", "London", "Berlin", "Paris", "Madrid", "C"));
        quizRepository.save(new Quiz("General Knowledge", "Which planet is closest to the sun?", "Venus", "Mercury", "Earth", "Mars", "B"));
        quizRepository.save(new Quiz("General Knowledge", "What is the largest ocean?", "Atlantic", "Indian", "Arctic", "Pacific", "D"));
        quizRepository.save(new Quiz("General Knowledge", "Who wrote Romeo and Juliet?", "Christopher Marlowe", "William Shakespeare", "Ben Jonson", "Thomas Kyd", "B"));
        quizRepository.save(new Quiz("General Knowledge", "What is the smallest country in the world?", "Monaco", "San Marino", "Vatican City", "Liechtenstein", "C"));
        quizRepository.save(new Quiz("General Knowledge", "Which element has the symbol 'Au'?", "Silver", "Aluminum", "Gold", "Argon", "C"));
        quizRepository.save(new Quiz("General Knowledge", "How many continents are there?", "5", "6", "7", "8", "C"));
        quizRepository.save(new Quiz("General Knowledge", "What is the capital of Japan?", "Osaka", "Tokyo", "Kyoto", "Hiroshima", "B"));
        quizRepository.save(new Quiz("General Knowledge", "Which country has the most population?", "India", "USA", "Indonesia", "China", "D"));
        quizRepository.save(new Quiz("General Knowledge", "What year did the Titanic sink?", "1912", "1915", "1920", "1905", "A"));

        // Science Questions
        quizRepository.save(new Quiz("Science", "What is the chemical formula for water?", "H2O2", "H2O", "H3O", "HO2", "B"));
        quizRepository.save(new Quiz("Science", "What is the speed of light?", "3 million m/s", "300 million m/s", "30 million m/s", "3 billion m/s", "B"));
        quizRepository.save(new Quiz("Science", "How many bones are in the human body?", "186", "206", "226", "246", "B"));
        quizRepository.save(new Quiz("Science", "What is the powerhouse of the cell?", "Nucleus", "Ribosome", "Mitochondria", "Golgi apparatus", "C"));
        quizRepository.save(new Quiz("Science", "What is the SI unit of force?", "Dyne", "Erg", "Newton", "Joule", "C"));
        quizRepository.save(new Quiz("Science", "What percentage of Earth's atmosphere is oxygen?", "21%", "35%", "50%", "78%", "A"));
        quizRepository.save(new Quiz("Science", "Which gas do plants absorb from the atmosphere?", "Oxygen", "Hydrogen", "Nitrogen", "Carbon Dioxide", "D"));
        quizRepository.save(new Quiz("Science", "What is the boiling point of water at sea level?", "90°C", "100°C", "110°C", "120°C", "B"));
        quizRepository.save(new Quiz("Science", "What is the most abundant element in the universe?", "Helium", "Hydrogen", "Oxygen", "Carbon", "B"));
        quizRepository.save(new Quiz("Science", "How many chambers does a human heart have?", "2", "3", "4", "5", "C"));

        // History Questions
        quizRepository.save(new Quiz("History", "In which year did World War II end?", "1943", "1944", "1945", "1946", "C"));
        quizRepository.save(new Quiz("History", "Who was the first President of the USA?", "John Adams", "Thomas Jefferson", "George Washington", "James Madison", "C"));
        quizRepository.save(new Quiz("History", "In which year did Columbus discover America?", "1490", "1491", "1492", "1493", "C"));
        quizRepository.save(new Quiz("History", "Who was the first Roman Emperor?", "Julius Caesar", "Augustus", "Nero", "Caligula", "B"));
        quizRepository.save(new Quiz("History", "What year did the Berlin Wall fall?", "1987", "1988", "1989", "1990", "C"));
        quizRepository.save(new Quiz("History", "Who wrote the Declaration of Independence?", "Benjamin Franklin", "John Adams", "Thomas Jefferson", "George Washington", "C"));
        quizRepository.save(new Quiz("History", "In which year did the French Revolution start?", "1787", "1788", "1789", "1790", "C"));
        quizRepository.save(new Quiz("History", "Who was the first person to walk on the moon?", "Buzz Aldrin", "Neil Armstrong", "John Glenn", "Alan Shepard", "B"));
        quizRepository.save(new Quiz("History", "What year was the Magna Carta signed?", "1112", "1150", "1215", "1280", "C"));
        quizRepository.save(new Quiz("History", "Who was the first Prime Minister of India?", "Sardar Patel", "Jawaharlal Nehru", "Rajendra Prasad", "Abul Kalam Azad", "B"));

        // Sports Questions
        quizRepository.save(new Quiz("Sports", "How many players are on a basketball team on the court?", "4", "5", "6", "7", "B"));
        quizRepository.save(new Quiz("Sports", "What is the maximum break in snooker?", "147", "150", "180", "200", "A"));
        quizRepository.save(new Quiz("Sports", "How many holes are on a standard golf course?", "9", "18", "36", "72", "B"));
        quizRepository.save(new Quiz("Sports", "In tennis, what is a score of 0 called?", "Nil", "Zero", "Love", "Blank", "C"));
        quizRepository.save(new Quiz("Sports", "What is the height of a basketball hoop?", "9 feet", "10 feet", "11 feet", "12 feet", "B"));
        quizRepository.save(new Quiz("Sports", "How many players are on a soccer field per team?", "9", "10", "11", "12", "C"));
        quizRepository.save(new Quiz("Sports", "What is the weight of a cricket ball?", "155g", "160g", "165g", "170g", "B"));
        quizRepository.save(new Quiz("Sports", "How many innings are in a cricket test match?", "1", "2", "3", "4", "B"));
        quizRepository.save(new Quiz("Sports", "What is the diameter of a basketball?", "9 inches", "9.43 inches", "10 inches", "10.5 inches", "B"));
        quizRepository.save(new Quiz("Sports", "How many points is a touchdown worth in American football?", "5", "6", "7", "8", "B"));

        System.out.println("Database initialized with sample questions!");
    }
}
