package com.ruics.ai.day01_llm_api;

import com.ruics.ai.llm.Agent;
import com.ruics.ai.llm.ChatModel;
import com.ruics.ai.llm.ChatRequest;
import com.ruics.ai.llm.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
@Component
public class PromptAgent implements Agent {

    private final ChatModel chatModel;
    private final String model;

    public PromptAgent(ChatModel chatModel,@Value("${ai.deepseek.model}") String model ){
        this.chatModel = chatModel;
        this.model = model;
    }
    @Override
    public String chat(String input) {

        String systemPrompt = """
        角色：你是一名专业的企业客户服务分析师。
        任务：请分析客户反馈，判断问题类型、情绪、严重程度、主要诉求和建议处理方案。
        要求：不要编造客户没有提供的信息，请使用简洁、明确的中文回答。
        """;
        ChatRequest request = new ChatRequest(
                model,
                List.of(
                        new ChatRequest.Message(
                                "system",
                                systemPrompt
                        ),
                        new ChatRequest.Message(
                                "user",
                                input
                        )
                ),
                1.0,
                UUID.randomUUID().toString()
        );
        ChatResponse response = chatModel.call(request);
        return response.content();

    }
}
