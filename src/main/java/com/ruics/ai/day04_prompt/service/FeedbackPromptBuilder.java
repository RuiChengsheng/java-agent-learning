package com.ruics.ai.day04_prompt.service;

import com.ruics.ai.llm.ChatMessage;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class FeedbackPromptBuilder {

    private final PromptService promptService;

    public FeedbackPromptBuilder(PromptService promptService) {
        this.promptService = promptService;
    }

    public List<ChatMessage> build(String productName, String feedback) {
        String systemPrompt = promptService.loadPrompt("feedback/system-json-v1.txt");
        String template =
                promptService.loadPrompt(
                        "feedback/user-template-v1.txt"
                );

        String userPrompt = promptService.render(
                template,
                Map.of(
                        "productName", productName,
                        "feedback", feedback
                )
        );
        return List.of(ChatMessage.system(systemPrompt), ChatMessage.user(userPrompt));
    }
}
