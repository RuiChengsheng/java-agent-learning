package com.ruics.ai.day06_retry;

import com.ruics.ai.llm.RetryProperties;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

/**
 * @description:
 * @author：Rui
 * @date: 2026/12/24
 */
@Component
public class ModelRetryExecutor {

    private final RetryProperties properties;

    public ModelRetryExecutor(RetryProperties properties){
        this.properties = properties;
    }


    public <T> T execute(Supplier<T> supplier){
        RuntimeException lastException = null;
        for (int attempt = 1; attempt <= properties.maxAttempts(); attempt++) {
            try {
                return supplier.get();
            }catch (RuntimeException e){
                lastException = e;
                if (!isRetryable(e) || attempt == properties.maxAttempts()){
                    throw e;
                }
                sleep(attempt);
            }
        }
        throw new ModelCallException(
                "模型调用失败",
                lastException
        );
    }


    private Boolean isRetryable(Throwable e){
        if (e instanceof HttpClientErrorException) {

            HttpStatusCode status =
                    ((HttpClientErrorException) e)
                            .getStatusCode();

            return status.value() == 429;
        }

        if (e instanceof HttpServerErrorException) {
            return true;
        }

        return e instanceof ResourceAccessException;
    }

    private void sleep(int attempt) {

        long base = properties.initialDelay()
                .toMillis();

        long max = properties.maxDelay()
                .toMillis();

        long exponential = Math.min(
                base * (1L << Math.min(attempt - 1, 10)),
                max
        );

        long jitter = ThreadLocalRandom.current()
                .nextLong(100, 500);

        try {

            Thread.sleep(
                    Math.min(exponential + jitter, max)
            );

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new ModelCallException(
                    "模型重试等待被中断",
                    e
            );
        }
    }
}
