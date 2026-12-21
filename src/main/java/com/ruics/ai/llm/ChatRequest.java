package com.ruics.ai.llm;

import java.util.List;

public record ChatRequest(
        String model,
        List<Message> messages,
        Double temperature,
        String requestId) {
    public record Message(
            String role,
            String content
    ) {
    }
}
