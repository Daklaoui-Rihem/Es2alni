package com.quiz.quiz_api.repository;

import com.quiz.quiz_api.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCategory(String category);
    
    @Query("SELECT DISTINCT q.category FROM Quiz q")
    List<String> findAllCategories();
}
