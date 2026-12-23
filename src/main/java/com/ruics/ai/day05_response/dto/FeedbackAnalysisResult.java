package com.ruics.ai.day05_response.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;


public record FeedbackAnalysisResult(
            @NotBlank
            String category,

            @NotBlank
            @Pattern(regexp = "LOW|MEDIUM|HIGH")
            String severity,

            @NotBlank
            String summary,

            @NotNull
            List<@NotBlank String> possibleCauses,

            @NotEmpty
            List<@NotBlank String> suggestions,

            @NotNull
            Boolean needVerification
    ) {
    }