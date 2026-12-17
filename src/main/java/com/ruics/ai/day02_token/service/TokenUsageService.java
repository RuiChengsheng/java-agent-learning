package com.ruics.ai.day02_token.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.ruics.ai.day01_llm_api.dto.ChatResponse;
import com.ruics.ai.day02_token.entity.TokenUsage;


public interface TokenUsageService extends IService<TokenUsage> {

    void saveTokenUsage(ChatResponse response, long durationMs);
}
