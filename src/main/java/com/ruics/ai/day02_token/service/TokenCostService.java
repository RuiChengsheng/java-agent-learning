package com.ruics.ai.day02_token.service;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class TokenCostService {
    /**
     * 示例价格：每百万 Token 的人民币价格。
     * 注意：仅用于教学演示，不能视为真实模型报价。
     */
    private static final BigDecimal INPUT_PRICE =
            new BigDecimal("1.00");

    private static final BigDecimal OUTPUT_PRICE =
            new BigDecimal("2.00");

    private static final BigDecimal MILLION =
            new BigDecimal("1000000");

    public BigDecimal calculate(
            Integer inputTokens,
            Integer outputTokens
    ) {
        int input = inputTokens == null ? 0 : inputTokens;
        int output = outputTokens == null ? 0 : outputTokens;

        BigDecimal inputCost = BigDecimal.valueOf(input)
                .multiply(INPUT_PRICE)
                .divide(MILLION, 12, RoundingMode.HALF_UP);

        BigDecimal outputCost = BigDecimal.valueOf(output)
                .multiply(OUTPUT_PRICE)
                .divide(MILLION, 12, RoundingMode.HALF_UP);

        return inputCost.add(outputCost)
                .setScale(8, RoundingMode.HALF_UP);
    }
}
