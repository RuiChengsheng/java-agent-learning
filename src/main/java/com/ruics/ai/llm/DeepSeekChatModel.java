package com.ruics.ai.llm;

import com.ruics.ai.day02_token.service.TokenUsageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
@Component
@Slf4j
public class DeepSeekChatModel implements ChatModel{

    private final RestClient restClient;
    private final String model;
    private final TokenUsageService tokenUsageService;

    public DeepSeekChatModel(RestClient deepseekRestClient, @Value("${ai.deepseek.model}") String model, TokenUsageService tokenUsageService) {
        this.restClient = deepseekRestClient;
        this.model = model;
        this.tokenUsageService = tokenUsageService;
    }

    @Override
    public ChatResponse call(List<ChatRequest.Message> messages) {
        long startTime = System.currentTimeMillis();
        ChatRequest request = new ChatRequest(model, messages, false);
        ChatResponse response = restClient.post().uri("/chat/completions").body(request).retrieve().body(ChatResponse.class);
        long durationMs =
                System.currentTimeMillis() - startTime;
        try {
            tokenUsageService.saveTokenUsage(response,  durationMs);
        } catch (Exception e) {
            log.error("Token Usage 保存失败", e);
        }
        return response;
    }
}
