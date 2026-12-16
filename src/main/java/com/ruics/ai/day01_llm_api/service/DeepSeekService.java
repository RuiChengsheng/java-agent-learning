package com.ruics.ai.day01_llm_api.service;


import com.ruics.ai.day01_llm_api.dto.ChatRequest;
import com.ruics.ai.day01_llm_api.dto.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class DeepSeekService {

    private final RestClient restClient;
    private final String model;

    public DeepSeekService(RestClient deepseekRestClient, @Value("${ai.deepseek.model}") String model) {
        this.restClient = deepseekRestClient;
        this.model = model;
    }


    public ChatResponse chat(String systemPrompt, String userPrompt){
        ChatRequest request = new ChatRequest(model,
                List.of(
                        new ChatRequest.Message("system", systemPrompt),
                        new ChatRequest.Message("user", userPrompt)
                ), false);

        return restClient.post().uri("/chat/completions").body(request).retrieve().body(ChatResponse.class);
    }
}
