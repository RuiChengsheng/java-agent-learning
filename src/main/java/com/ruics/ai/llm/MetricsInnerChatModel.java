package com.ruics.ai.llm;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MetricsInnerChatModel implements ChatModel{

    private final ChatModel chatModel;

    public MetricsInnerChatModel(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public ChatResponse call(ChatRequest request) {
        long startTime = System.currentTimeMillis();
        ChatResponse response = chatModel.call(request);
        long endTime = System.currentTimeMillis();
        long elapsedTime = endTime - startTime;
        log.info("Call response took {} ms", elapsedTime);
        return response;
    }
}
