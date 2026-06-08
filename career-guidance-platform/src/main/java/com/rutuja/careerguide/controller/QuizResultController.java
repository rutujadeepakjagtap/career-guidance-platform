package com.rutuja.careerguide.controller;

import com.rutuja.careerguide.entity.QuizResult;
import com.rutuja.careerguide.service.QuizResultService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/results")
public class QuizResultController {

    private final QuizResultService service;

    public QuizResultController(QuizResultService service) {
        this.service = service;
    }

    @PostMapping
    public QuizResult saveResult(
            @RequestBody QuizResult result) {

        return service.saveResult(result);
    }

    @GetMapping
    public List<QuizResult> getAllResults() {
        return service.getAllResults();
    }
}