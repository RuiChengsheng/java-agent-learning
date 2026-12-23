package com.ruics.ai.llm;

import java.util.List;

public record ChatRequest(
        String model,
        List<ChatMessage> messages,
        Double temperature,
        String requestId,
        Integer max_tokens,
        ResponseFormat response_format) {

    public record ResponseFormat(String type){

    }
}
