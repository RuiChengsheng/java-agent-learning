package com.ruics.ai.llm;

import com.ruics.ai.day02_token.service.TokenUsageService;
import com.ruics.ai.llm.deepseek.DeepSeekChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

@Configuration
public class ChatModelConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public RestClient deepseekRestClient(RestClient.Builder builder,
                                         @Value("${ai.deepseek.base-url}") String baseUrl,
                                         @Value("${ai.deepseek.api-key}") String apiKey) {
        return builder.baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    @Bean
    public ChatModel chatModel(
            RestClient deepSeekRestClient,
            TokenUsageService tokenUsageService) {

        ChatModel deepSeek = new DeepSeekChatModel(
                deepSeekRestClient
        );
        return new UsageRecordingChatModel(new MetricsInnerChatModel(deepSeek), tokenUsageService);

//        UsageRecordingChatModel usageRecordingChatModel = new UsageRecordingChatModel(
//                deepSeek,
//                tokenUsageService
//        );
//        return new MetricsOutChatModel(usageRecordingChatModel);
    }
}
