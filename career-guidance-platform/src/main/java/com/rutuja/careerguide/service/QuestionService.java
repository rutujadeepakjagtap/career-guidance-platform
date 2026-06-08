package com.rutuja.careerguide.service;

import com.rutuja.careerguide.entity.Question;
import com.rutuja.careerguide.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository repository;

    public QuestionService(QuestionRepository repository) {
        this.repository = repository;
    }

    public List<Question> getAllQuestions() {
        return repository.findAll();
    }

    public Question saveQuestion(Question question) {
        return repository.save(question);
    }
}