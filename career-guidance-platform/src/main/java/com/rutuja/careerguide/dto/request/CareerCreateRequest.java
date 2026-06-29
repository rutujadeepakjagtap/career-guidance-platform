package com.rutuja.careerguide.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CareerCreateRequest {

    @NotBlank(message = "Career title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Required skills are required")
    private String requiredSkills;

    @NotBlank(message = "Average salary is required")
    private String averageSalary;

    @NotBlank(message = "Roadmap is required")
    private String roadmap;
}