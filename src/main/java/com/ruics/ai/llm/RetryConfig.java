package com.ruics.ai.llm;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/24
 */
@EnableConfigurationProperties(RetryProperties.class)
@Configuration
public class RetryConfig {
}
