package com.rutuja.careerguide.controller;

import com.rutuja.careerguide.entity.Question;
import com.rutuja.careerguide.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return service.getAllQuestions();
    }

    @PostMapping
    public Question addQuestion(
            @RequestBody Question question) {
        return service.saveQuestion(question);
    }
}