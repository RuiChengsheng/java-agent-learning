package com.ruics.ai.day05_response.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;


public record FeedbackAnalysisResult(
            //问题类型
            @NotBlank
            String category,

            //情绪
            @NotBlank
            @Pattern(regexp = "POSITIVE|NEUTRAL|NEGATIVE")
            String sentiment,

            //严重程度
            @NotBlank
            @Pattern(regexp = "LOW|MEDIUM|HIGH")
            String severity,

            //问题摘要
            @NotBlank
            String summary,

            //客户诉求
            @NotBlank
            String customerDemand,

            //可能原因
            @NotNull
            List<@NotBlank String> possibleCauses,
            //处理建议
            @NotEmpty
            List<@NotBlank String> suggestions,

            @NotNull
            Boolean needVerification
    ) {
    }