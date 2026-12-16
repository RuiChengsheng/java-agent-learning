package com.ruics.ai.day01_llm_api.controller;

import com.ruics.ai.day01_llm_api.service.FeedbackAnalysisService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackAnalysisService analysisService;

    public FeedbackController(
            FeedbackAnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/analyze")
    public FeedbackAnalysisService.FeedbackAnalysisResult analyze(
            @RequestBody FeedbackRequest request) {

        return analysisService.analyze(request.content());
    }

    public record FeedbackRequest(String content) {
    }
}