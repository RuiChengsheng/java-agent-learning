package com.ruics.ai.llm;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MetricsChatModel implements ChatModel{

    private final ChatModel chatModel;

    public MetricsChatModel(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    @Override
    public ChatResponse call(ChatRequest request) {
        long startTime = System.nanoTime();
        try {
            return chatModel.call(request);
        }finally {
            long endTime = System.nanoTime();
            long elapsedTime = (endTime - startTime)/ 1_000_000L;
            log.info("Call response took {} ms", elapsedTime);
        }
    }
}
