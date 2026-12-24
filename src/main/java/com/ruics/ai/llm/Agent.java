package com.ruics.ai.llm;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/18
 */
public interface Agent {

    String chat(String input);
    String chat(String input, String businessRequestId);
}
