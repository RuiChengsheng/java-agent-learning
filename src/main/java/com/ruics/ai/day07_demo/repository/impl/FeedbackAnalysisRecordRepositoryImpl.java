package com.ruics.ai.day07_demo.repository.impl;

import com.baomidou.mybatisplus.spring.repository.CrudRepository;
import com.ruics.ai.day05_response.dto.FeedbackAnalysisResult;
import com.ruics.ai.day07_demo.entity.FeedbackAnalysisRecord;
import com.ruics.ai.day07_demo.mapper.FeedbackAnalysisRecordMapper;
import com.ruics.ai.day07_demo.repository.FeedbackAnalysisRecordRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public class FeedbackAnalysisRecordRepositoryImpl extends CrudRepository<FeedbackAnalysisRecordMapper, FeedbackAnalysisRecord> implements FeedbackAnalysisRecordRepository {


    @Override
    public void saveRecord(FeedbackAnalysisResult result, String businessRequestId, String feedback) {

        FeedbackAnalysisRecord record = FeedbackAnalysisRecord.builder()
                .businessRequestId(businessRequestId)
                .feedback(feedback)
                .category(result.category())
                .sentiment(result.sentiment())
                .severity(result.severity())
                .summary(result.summary())
                .suggestions(String.join(",", result.suggestions()))
                .possibleCauses(String.join(",", result.possibleCauses()))
                .customerDemand(result.customerDemand())
                .createdAt(LocalDateTime.now())
                .build();
        save(record);
    }
}
