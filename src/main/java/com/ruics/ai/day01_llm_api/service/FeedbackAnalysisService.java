package com.ruics.ai.day01_llm_api.service;

import com.ruics.ai.day01_llm_api.PromptAgent;
import com.ruics.ai.day02_token.service.TokenUsageService;

import com.ruics.ai.day05_response.dto.FeedbackAnalysisResult;
import com.ruics.ai.day05_response.service.StructuredOutputService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class FeedbackAnalysisService {

    private final PromptAgent promptAgent;
    private final StructuredOutputService structuredOutputService;

    public FeedbackAnalysisService(PromptAgent promptAgent, StructuredOutputService structuredOutputService) {
        this.promptAgent = promptAgent;
        this.structuredOutputService = structuredOutputService;
    }

    public FeedbackAnalysisResult analyze(String feedback){
        String content = promptAgent.chat(feedback);
        return structuredOutputService.convert(content, FeedbackAnalysisResult.class);
    }


}
