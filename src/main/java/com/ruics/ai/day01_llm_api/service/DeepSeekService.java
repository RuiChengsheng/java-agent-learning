package com.ruics.ai.day01_llm_api.service;


import com.ruics.ai.llm.ChatMessage;
import com.ruics.ai.llm.ChatRequest;
import com.ruics.ai.llm.ChatResponse;
import com.ruics.ai.llm.deepseek.DeepSeekChatRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Service
public class DeepSeekService {

    private final RestClient restClient;
    private final String model;

    public DeepSeekService(RestClient deepseekRestClient, @Value("${ai.deepseek.model}") String model) {
        this.restClient = deepseekRestClient;
        this.model = model;
    }


    public ChatResponse chat(String systemPrompt, String userPrompt){
        DeepSeekChatRequest request = new DeepSeekChatRequest(model,
                List.of(
                        ChatMessage.system(systemPrompt),
                        ChatMessage.user(userPrompt)
                ),
                1.0,
                2048,
                new DeepSeekChatRequest.ResponseFormat("json_object"));

        return restClient.post().uri("/chat/completions").body(request).retrieve().body(ChatResponse.class);
    }
}
