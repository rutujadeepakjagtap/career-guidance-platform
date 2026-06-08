package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.QuizResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizResultRepository
        extends JpaRepository<QuizResult, Long> {
}