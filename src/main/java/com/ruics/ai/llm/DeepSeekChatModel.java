package com.ruics.ai.llm;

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
public class DeepSeekChatModel implements ChatModel{

    private final RestClient restClient;
    private final String model;

    public DeepSeekChatModel(RestClient deepseekRestClient, @Value("${ai.deepseek.model}") String model) {
        this.restClient = deepseekRestClient;
        this.model = model;
    }

    @Override
    public ChatResponse call(List<ChatRequest.Message> messages) {
        ChatRequest request = new ChatRequest(model, messages, false);
        return restClient.post().uri("/chat/completions").body(request).retrieve().body(ChatResponse.class);
    }
}
