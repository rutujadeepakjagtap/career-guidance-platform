package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository
        extends JpaRepository<Question, Long> {
}