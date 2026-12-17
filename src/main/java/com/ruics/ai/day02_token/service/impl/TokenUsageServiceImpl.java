package com.ruics.ai.day02_token.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.ruics.ai.day01_llm_api.dto.ChatResponse;
import com.ruics.ai.day02_token.entity.TokenUsage;
import com.ruics.ai.day02_token.mapper.TokenUsageMapper;
import com.ruics.ai.day02_token.service.TokenCostService;
import com.ruics.ai.day02_token.service.TokenUsageService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
public class TokenUsageServiceImpl extends ServiceImpl<TokenUsageMapper, TokenUsage> implements TokenUsageService {

    @Resource
    private TokenCostService tokenCostService;

    @Override
    public void saveTokenUsage(ChatResponse response, long durationMs) {
        ChatResponse.Usage usage = response.usage();
        if (usage == null) {
            log.info("TokenUsageServiceImpl.saveTokenUsage: usage is null");
            return;
        }
        try {
            TokenUsage tokenUsage = TokenUsage.builder()
                    .requestId(response.id())
                    .model(response.model())
                    .inputTokens(usage.prompt_tokens())
                    .outputTokens(usage.completion_tokens())
                    .totalTokens(usage.total_tokens())
                    .estimatedCost(tokenCostService.calculate(usage.prompt_tokens(), usage.completion_tokens()))
                    .createdAt(LocalDateTime.now())
                    .durationMs(durationMs)
                    .cachedTokens(usage.prompt_tokens_details().cached_tokens())
                    .build();
            this.save(tokenUsage);
        }catch (Exception e){
            log.info("TokenUsageServiceImpl.saveTokenUsage: exception"+e.getMessage());
        }
    }
}
