package com.ruics.ai.llm;

import java.util.List;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
public interface ChatModel {

    /**
     * 调用模型，获取结果
     * @param messages
     * @return
     */
    ChatResponse call(List<ChatRequest.Message> messages);
}
