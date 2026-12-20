package com.ruics.ai.llm.deepseek;

import java.util.List;

public record DeepSeekChatResponse(String id, List<Choice> choices, Usage usage, String model) {

    public record Choice(Message message, String finish_reason){
        public record Message(String role, String content) {}
    }
    public record Usage(
            Integer prompt_tokens,
            Integer completion_tokens,
            Integer total_tokens,
            Integer prompt_cache_hit_tokens,
            Integer prompt_cache_miss_tokens,
            PromptTokensDetails prompt_tokens_details,
            CompletionTokensDetails completion_tokens_details
    ) {

        public record PromptTokensDetails(Integer cached_tokens){}
        public record CompletionTokensDetails(Integer reasoning_tokens){}
    }
}
