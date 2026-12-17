package com.ruics.ai.day02_token.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruics.ai.day02_token.entity.TokenUsage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TokenUsageMapper extends BaseMapper<TokenUsage> {
}
