package com.ruics.ai.day01_llm_api.dto;

import java.util.List;

public record ChatRequest(String model, List<Message> messages, Boolean stream) {

    public record Message(String role, String content) {

    }
}
