package com.ruics.ai.day05_response.service;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Set;


@Service
public class StructuredOutputService {

    private final ObjectMapper objectMapper;

    private final Validator validator;

    public StructuredOutputService(ObjectMapper objectMapper, Validator validator) {
        this.objectMapper = objectMapper;
        this.validator = validator;
    }


    public <T> T convert(String content, Class<T> targetType) {
        if (content == null || content.isEmpty()) {
            throw new IllegalArgumentException("转换的内容不能为空");
        }

        try {
            T result = objectMapper.readValue(content, targetType);

            Set<ConstraintViolation<T>> violations = validator.validate(result);
            if (!violations.isEmpty()) {
                throw new IllegalArgumentException(
                        violations.toString()
                );
            }
            return result;
        }catch (Exception e) {
            throw new IllegalStateException(
                    "JSON 解析失败",
                    e
            );
        }
    }
}
