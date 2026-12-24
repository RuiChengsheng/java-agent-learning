package com.ruics.ai.llm;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/24
 */
@ConfigurationProperties(prefix = "ai.deepseek.retry")
public record RetryProperties(int maxAttempts, Duration initialDelay, Duration maxDelay) {
}
