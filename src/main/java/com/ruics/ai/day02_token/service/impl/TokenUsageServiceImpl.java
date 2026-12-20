package com.ruics.ai.day02_token.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.ruics.ai.llm.ChatResponse;
import com.ruics.ai.day02_token.entity.TokenUsage;
import com.ruics.ai.day02_token.mapper.TokenUsageMapper;
import com.ruics.ai.day02_token.service.TokenCostService;
import com.ruics.ai.day02_token.service.TokenUsageService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
public class TokenUsageServiceImpl extends ServiceImpl<TokenUsageMapper, TokenUsage> implements TokenUsageService {

//    @Resource
//    private TokenCostService tokenCostService;

    @Override
    public void saveTokenUsage(ChatResponse response) {
        try {
            TokenUsage tokenUsage = TokenUsage.builder()
                    .businessRequestId(UUID.randomUUID().toString())
                    .modelCallId(UUID.randomUUID().toString())
                    .userId(null)
                    .agentName(null)
                    .modelName(response.model())
                    .provider(response.provider())
                    .promptTokens(response.usage().promptTokens())
                    .completionTokens(response.usage().completionTokens())
                    .totalTokens(response.usage().totalTokens())
                    .cachedTokens(response.usage().cachedTokens())
                    .reasoningTokens(response.usage().reasoningTokens())
                    .createdAt(LocalDateTime.now())
                    .build();
            this.save(tokenUsage);
        }catch (Exception e){
            log.info("TokenUsageServiceImpl.saveTokenUsage: exception"+e.getMessage());
        }
    }
}
