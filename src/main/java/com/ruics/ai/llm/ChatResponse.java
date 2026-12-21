package com.ruics.ai.llm;

import java.util.List;

public record ChatResponse(
        String content,
        String model,
        String provider,
        String finishReason,
        Usage usage,
        String requestId
) {

    public record Usage(
            Integer promptTokens,
            Integer completionTokens,
            Integer totalTokens,
            Integer cachedTokens,
            Integer reasoningTokens
    ) {

    }
}
