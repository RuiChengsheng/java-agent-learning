package com.ruics.ai.day02_token.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@TableName("ai_token_usage")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TokenUsage {

    @TableId("id")
    private Long id;

    @TableField("business_request_id")
    private String businessRequestId;

    @TableField("model_call_id")
    private String modelCallId;

    @TableField("user_id")
    private Long userId;

    @TableField("provider")
    private String provider;

    @TableField("agent_name")
    private String agentName;

    @TableField("model_name")
    private String modelName;

    @TableField("prompt_tokens")
    private Integer promptTokens;

    @TableField("completion_tokens")
    private Integer completionTokens;

    @TableField("total_tokens")
    private Integer totalTokens;

    @TableField("reasoning_tokens")
    private Integer reasoningTokens;

    @TableField("cached_tokens")
    private Integer cachedTokens;

    @TableField("created_at")
    private LocalDateTime createdAt;














}
