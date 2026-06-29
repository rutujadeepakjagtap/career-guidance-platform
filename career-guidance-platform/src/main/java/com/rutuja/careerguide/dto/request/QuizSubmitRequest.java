package com.rutuja.careerguide.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuizSubmitRequest {

    @NotNull(message = "User Id is required")
    private Long userId;

    @NotBlank(message = "Quiz result is required")
    private String result;

    @NotNull(message = "Score is required")
    private Integer score;
}