package com.ruics.ai.day01_llm_api.service;

import com.ruics.ai.day01_llm_api.PromptAgent;
import com.ruics.ai.llm.ChatResponse;
import com.ruics.ai.day02_token.service.TokenUsageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FeedbackAnalysisService {

    private final PromptAgent promptAgent;
    private final TokenUsageService tokenUsageService;
    public FeedbackAnalysisService(PromptAgent promptAgent, TokenUsageService tokenUsageService) {
        this.tokenUsageService = tokenUsageService;
        this.promptAgent = promptAgent;
    }

    public String analyze(String feedback){

        return promptAgent.chat("请分析以下客户反馈：\n" + feedback);
    }

    public record FeedbackAnalysisResult(
            String analysis,
            String model,
            Integer inputTokens,
            Integer outputTokens,
            Integer totalTokens
    ) {
    }
}
