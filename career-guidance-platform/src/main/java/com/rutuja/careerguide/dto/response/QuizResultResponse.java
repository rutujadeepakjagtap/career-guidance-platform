package com.rutuja.careerguide.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizResultResponse {

    private Long id;

    private String studentName;

    private String userEmail;

    private Integer aptitudeScore;

    private Integer logicalScore;

    private Integer managementScore;

    private Integer creativityScore;

    private Integer totalScore;

    private String recommendedCareer;
}