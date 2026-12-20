package com.ruics.ai.llm.deepseek;

import com.ruics.ai.day02_token.service.TokenUsageService;
import com.ruics.ai.llm.ChatModel;
import com.ruics.ai.llm.ChatRequest;
import com.ruics.ai.llm.ChatResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
@Component
@Slf4j
public class DeepSeekChatModel implements ChatModel {

    private final RestClient restClient;

    public DeepSeekChatModel(RestClient deepseekRestClient) {
        this.restClient = deepseekRestClient;
    }

    @Override
    public ChatResponse call(ChatRequest request) {
        DeepSeekChatResponse deepSeekResponse = restClient.post()
                .uri("/chat/completions")
                .body(request).retrieve()
                .body(DeepSeekChatResponse.class);
        if (deepSeekResponse == null || deepSeekResponse.choices() == null || deepSeekResponse.choices().isEmpty()) {
            throw new IllegalStateException("deepseek 没有响应");
        }

        ChatResponse.Usage usage = null;
        if (deepSeekResponse.usage() != null) {
            DeepSeekChatResponse.Usage deepSeekUsage = deepSeekResponse.usage();
            usage = new ChatResponse.Usage(
                    deepSeekUsage.prompt_tokens(),
                    deepSeekUsage.completion_tokens(),
                    deepSeekUsage.total_tokens(),
                    deepSeekUsage.prompt_tokens_details() == null
                            ? null
                            : deepSeekUsage.prompt_tokens_details()
                            .cached_tokens(),
                    deepSeekUsage.completion_tokens_details() == null
                            ? null
                            : deepSeekUsage.completion_tokens_details()
                            .reasoning_tokens()

            );
        }
        return new ChatResponse(
                deepSeekResponse.choices().get(0).message().content(),
                deepSeekResponse.model(),
                "deepseek",
                deepSeekResponse.choices().get(0).finish_reason(),
                usage
        );
    }
}
