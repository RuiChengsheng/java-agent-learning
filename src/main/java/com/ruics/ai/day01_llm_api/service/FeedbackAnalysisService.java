package com.ruics.ai.day01_llm_api.service;

import com.ruics.ai.day01_llm_api.PromptAgent;
import com.ruics.ai.day02_token.service.TokenUsageService;

import com.ruics.ai.day05_response.dto.FeedbackAnalysisResult;
import com.ruics.ai.day05_response.service.StructuredOutputService;
import com.ruics.ai.day07_demo.repository.FeedbackAnalysisRecordRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@Slf4j
public class FeedbackAnalysisService {

    private final PromptAgent promptAgent;
    private final StructuredOutputService structuredOutputService;
    private final FeedbackAnalysisRecordRepository feedbackAnalysisRecordRepository;

    public FeedbackAnalysisService(PromptAgent promptAgent, StructuredOutputService structuredOutputService, FeedbackAnalysisRecordRepository feedbackAnalysisRecordRepository) {
        this.promptAgent = promptAgent;
        this.structuredOutputService = structuredOutputService;
        this.feedbackAnalysisRecordRepository = feedbackAnalysisRecordRepository;
    }

    public FeedbackAnalysisResult analyze(String feedback){
        String businessRequestId = UUID.randomUUID().toString();
        String content = promptAgent.chat(feedback, businessRequestId);
        FeedbackAnalysisResult result = structuredOutputService.convert(content, FeedbackAnalysisResult.class);
        feedbackAnalysisRecordRepository.saveRecord(result, businessRequestId, feedback);
        return result;
    }


}
