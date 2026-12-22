package com.rutuja.careerguide.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "quiz_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentName;

    @Min(0)
    @Max(100)
    private Integer aptitudeScore;

    @Min(0)
    @Max(100)
    private Integer logicalScore;

    @Min(0)
    @Max(100)
    private Integer managementScore;

    @Min(0)
    @Max(100)
    private Integer creativityScore;

    @Min(0)
    @Max(400)
    private Integer totalScore;

    @Builder.Default
    private LocalDate quizDate = LocalDate.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "career_id")
    private Career career;

    private String recommendedCareer;
}