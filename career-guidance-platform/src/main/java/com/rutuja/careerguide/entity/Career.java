package com.rutuja.careerguide.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "careers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Career {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 20)
    @NotBlank(message = "Career code is required")
    private String careerCode;

    @Column(nullable = false)
    @NotBlank(message = "Career name is required")
    private String careerName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String requiredSkills;

    @Column(columnDefinition = "TEXT")
    private String educationPath;

    @Min(value = 0, message = "Average salary cannot be negative")
    private Double averageSalary;

    @Column(columnDefinition = "TEXT")
    private String futureScope;

    @NotBlank(message = "Category is required")
    private String category;

    private Integer duration;

    @Builder.Default
    private Boolean active = true;

    @OneToMany(mappedBy = "career", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<QuizResult> quizResults = new ArrayList<>();

    @OneToMany(mappedBy = "career", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<RecommendationHistory> recommendations = new ArrayList<>();
}