package com.ruics.ai.llm;


import com.ruics.ai.day02_token.service.TokenUsageService;

public class UsageRecordingChatModel implements ChatModel {

    private final ChatModel delegate;
    private final TokenUsageService tokenUsageService;

    public UsageRecordingChatModel(
            ChatModel delegate,
            TokenUsageService tokenUsageService) {
        this.delegate = delegate;
        this.tokenUsageService = tokenUsageService;
    }

    @Override
    public ChatResponse call(ChatRequest request) {

        // 1. 调用真正的模型
        ChatResponse response = delegate.call(request);

        // 2. 模型返回后，记录 Usage
        if (response.usage() != null) {
            tokenUsageService.saveTokenUsage(response);
        }

        // 3. 返回原始统一响应
        return response;
    }
}