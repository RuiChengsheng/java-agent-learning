package com.ruics.ai.llm.deepseek;

import com.ruics.ai.llm.ChatMessage;
import com.ruics.ai.llm.ChatRequest;

import java.util.List;

public record DeepSeekChatRequest(
        String model,
        List<ChatMessage> messages,
        Double temperature,
        Integer max_tokens,
        ResponseFormat response_format) {

    public record ResponseFormat(String type){

    }

}
