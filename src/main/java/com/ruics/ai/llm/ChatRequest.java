package com.ruics.ai.llm;

import java.util.List;

public record ChatRequest(String model, List<Message> messages, Boolean stream) {

    public record Message(String role, String content) {

    }
}
