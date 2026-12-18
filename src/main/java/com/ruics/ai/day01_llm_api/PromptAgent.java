package com.ruics.ai.day01_llm_api;

import com.ruics.ai.llm.Agent;
import com.ruics.ai.llm.ChatModel;
import com.ruics.ai.llm.ChatRequest;
import com.ruics.ai.llm.ChatResponse;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
@Component
public class PromptAgent implements Agent {

    private final ChatModel chatModel;

    public PromptAgent(ChatModel chatModel){
        this.chatModel = chatModel;
    }
    @Override
    public String chat(String input) {

        String systemPrompt = """
        角色：你是一名专业的企业客户服务分析师。
        任务：请分析客户反馈，判断问题类型、情绪、严重程度、主要诉求和建议处理方案。
        要求：不要编造客户没有提供的信息，请使用简洁、明确的中文回答。
        """;
        ChatResponse response = chatModel.call(List.of(
                new ChatRequest.Message("system", systemPrompt),
                new ChatRequest.Message("user", input)));
        try {
            tokenUsageService.record(response);
        } catch (Exception e) {
            log.error("Token Usage 保存失败", e);
        }
    }
}
