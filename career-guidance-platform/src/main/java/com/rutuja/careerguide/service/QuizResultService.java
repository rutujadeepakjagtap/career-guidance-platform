package com.rutuja.careerguide.service;

import com.rutuja.careerguide.entity.QuizResult;
import com.rutuja.careerguide.repository.QuizResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizResultService {

    private final QuizResultRepository repository;

    public QuizResultService(QuizResultRepository repository) {
        this.repository = repository;
    }

    public QuizResult saveResult(QuizResult result) {
        return repository.save(result);
    }

    public List<QuizResult> getResultsByStudentName(
            String studentName) {

        return repository.findByStudentName(studentName);
    }
    public List<QuizResult> getResultsByUserId(
            Long userId) {

        return repository.findByUserId(userId);
    }
}