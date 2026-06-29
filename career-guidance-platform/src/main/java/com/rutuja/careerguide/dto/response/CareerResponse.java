package com.rutuja.careerguide.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CareerResponse {

    private Long id;

    private String title;

    private String description;

    private String requiredSkills;

    private String averageSalary;

    private String roadmap;

    private String qualification;

    private String jobMarket;

    private String growthOpportunities;
}