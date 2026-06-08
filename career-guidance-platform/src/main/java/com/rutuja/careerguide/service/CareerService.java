package com.rutuja.careerguide.service;

import com.rutuja.careerguide.entity.Career;
import com.rutuja.careerguide.repository.CareerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareerService {

    private final CareerRepository repository;

    public CareerService(CareerRepository repository) {
        this.repository = repository;
    }

    public List<Career> getAllCareers() {
        return repository.findAll();
    }

    public Career saveCareer(Career career) {
        return repository.save(career);
    }
}