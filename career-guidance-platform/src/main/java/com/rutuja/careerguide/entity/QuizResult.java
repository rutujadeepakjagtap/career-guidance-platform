package com.rutuja.careerguide.entity;

import jakarta.persistence.*;
import lombok.*;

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

    private String studentName;

    private int aptitudeScore;

    private int logicalScore;

    private int managementScore;

    private int creativityScore;

    private String recommendedCareer;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}