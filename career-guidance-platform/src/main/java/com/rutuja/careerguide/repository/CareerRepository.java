package com.rutuja.careerguide.repository;

import com.rutuja.careerguide.entity.Career;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareerRepository
        extends JpaRepository<Career, Long> {
}