package com.ruics.ai.day01_llm_api;

import com.ruics.ai.day04_prompt.service.FeedbackPromptBuilder;
import com.ruics.ai.llm.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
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

    public PromptAgent(ChatModel chatModel,@Value("${ai.deepseek.model}") String model, FeedbackPromptBuilder feedbackPromptBuilder){
        this.chatModel = chatModel;
        this.model = model;
        this.feedbackPromptBuilder = feedbackPromptBuilder;
    }
    @Override
    public String chat(String input) {


        ChatRequest request = new ChatRequest(
                model,
                feedbackPromptBuilder.build("智能保温杯", input),
                1.0,
                UUID.randomUUID().toString()
        );
        ChatResponse response = chatModel.call(request);
        return response.content();

    }
}
