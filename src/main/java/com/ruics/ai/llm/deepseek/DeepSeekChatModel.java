package com.ruics.ai.llm.deepseek;

import com.ruics.ai.day06_retry.ModelRetryExecutor;
import com.ruics.ai.llm.ChatModel;
import com.ruics.ai.llm.ChatRequest;
import com.ruics.ai.llm.ChatResponse;
import org.springframework.web.client.RestClient;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
public class DeepSeekChatModel implements ChatModel {

    private final RestClient restClient;

    private final ModelRetryExecutor retryExecutor;

    public DeepSeekChatModel(RestClient deepseekRestClient, ModelRetryExecutor retryExecutor) {
        this.restClient = deepseekRestClient;
        this.retryExecutor = retryExecutor;
    }

    @Override
    public ChatResponse call(ChatRequest request) {


        DeepSeekChatRequest deepSeekChatRequest = new DeepSeekChatRequest(
                request.model(),
                request.messages(),
                request.temperature(),
                2048,
                new DeepSeekChatRequest.ResponseFormat("json_object")
        );
        DeepSeekChatResponse deepSeekResponse = retryExecutor.execute(
                ()-> restClient.post()
                .uri("/chat/completions")
                .body(deepSeekChatRequest).retrieve()
                .body(DeepSeekChatResponse.class));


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
                usage,
                request.requestId()
        );
    }
}
