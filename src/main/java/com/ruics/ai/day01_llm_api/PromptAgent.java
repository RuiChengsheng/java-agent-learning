package com.ruics.ai.day01_llm_api;

import com.ruics.ai.day04_prompt.service.FeedbackPromptBuilder;
import com.ruics.ai.day05_response.service.StructuredOutputService;
import com.ruics.ai.llm.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
@Component
public class PromptAgent implements Agent {

    private final ChatModel chatModel;
    private final String model;
    private final FeedbackPromptBuilder feedbackPromptBuilder;
    private final StructuredOutputService outputService;

    public PromptAgent(ChatModel chatModel,
                       @Value("${ai.deepseek.model}") String model,
                       FeedbackPromptBuilder feedbackPromptBuilder,
                       StructuredOutputService  outputService) {
        this.chatModel = chatModel;
        this.model = model;
        this.feedbackPromptBuilder = feedbackPromptBuilder;
        this.outputService = outputService;

    }
    @Override
    public String chat(String input) {

        return chat(input, UUID.randomUUID().toString());

    }

    @Override
    public String chat(String input, String businessRequestId) {
        ChatRequest request = new ChatRequest(
                model,
                feedbackPromptBuilder.build("智能保温杯", input),
                1.0,
                businessRequestId
        );
        ChatResponse response = chatModel.call(request);
        return response.content();
    }
}
