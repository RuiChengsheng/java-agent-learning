package com.ruics.ai.day02_token.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("ai_token_usage")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TokenUsage {

    @TableId("id")
    private Long id;

    @TableField("request_id")
    private String requestId;

    @TableField("model")
    private String model;

    @TableField("input_tokens")
    private Integer inputTokens;

    @TableField("output_tokens")
    private Integer outputTokens;

    @TableField("total_tokens")
    private Integer totalTokens;

    @TableField("cached_tokens")
    private Integer cachedTokens;

    @TableField("duration_ms")
    private Long durationMs;

    @TableField("estimated_cost")
    private BigDecimal estimatedCost;

    @TableField("created_at")
    private LocalDateTime createdAt;














}
