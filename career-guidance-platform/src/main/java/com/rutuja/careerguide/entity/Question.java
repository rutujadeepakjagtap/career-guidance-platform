package com.rutuja.careerguide.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "questions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1000)
    @NotBlank(message = "Question text is required")
    private String questionText;

    @Column(nullable = false)
    @NotBlank(message = "Option A is required")
    private String optionA;

    @Column(nullable = false)
    @NotBlank(message = "Option B is required")
    private String optionB;

    @Column(nullable = false)
    @NotBlank(message = "Option C is required")
    private String optionC;

    @Column(nullable = false)
    @NotBlank(message = "Option D is required")
    private String optionD;

    @Column(nullable = false)
    @NotBlank(message = "Correct answer is required")
    private String correctAnswer;

    @Column(nullable = false)
    @NotBlank(message = "Category is required")
    private String category;

    @Column(nullable = false)
    @NotBlank(message = "Difficulty is required")
    private String difficulty;

    @Min(value = 1, message = "Marks must be at least 1")
    @Max(value = 10, message = "Marks cannot exceed 10")
    @Builder.Default
    private Integer marks = 1;

    @Builder.Default
    private Boolean active = true;
}