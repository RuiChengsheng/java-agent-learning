package com.ruics.ai.day01_llm_api.service;

import com.alibaba.fastjson2.JSON;
import com.ruics.ai.day01_llm_api.dto.ChatResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class FeedbackAnalysisService {

    private final DeepSeekService deepSeekService;

    public FeedbackAnalysisService(DeepSeekService deepSeekService) {
        this.deepSeekService = deepSeekService;
    }

    public FeedbackAnalysisResult analyze(String feedback){
        String systemPrompt = """
        角色：你是一名专业的企业客户服务分析师。
        任务：请分析客户反馈，判断问题类型、情绪、严重程度、主要诉求和建议处理方案。
        要求：不要编造客户没有提供的信息，请使用简洁、明确的中文回答。
        """;
        ChatResponse response = deepSeekService.chat(systemPrompt, "请分析以下客户反馈：\n" + feedback);
        log.info("llm 返回信息 ：{}", JSON.toJSONString(response));
        String answer = response.choices().get(0).message().content();
        ChatResponse.Usage usage = response.usage();
        return new FeedbackAnalysisResult(
                answer,
                response.model(),
                usage.prompt_tokens(),
                usage.completion_tokens(),
                usage.total_tokens()
        );
    }

    public record FeedbackAnalysisResult(
            String analysis,
            String model,
            Integer inputTokens,
            Integer outputTokens,
            Integer totalTokens
    ) {
    }
}
