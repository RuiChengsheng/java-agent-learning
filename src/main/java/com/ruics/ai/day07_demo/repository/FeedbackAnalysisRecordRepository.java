package com.ruics.ai.day07_demo.repository;

import com.baomidou.mybatisplus.extension.repository.IRepository;
import com.ruics.ai.day05_response.dto.FeedbackAnalysisResult;
import com.ruics.ai.day07_demo.entity.FeedbackAnalysisRecord;

public interface FeedbackAnalysisRecordRepository extends IRepository<FeedbackAnalysisRecord> {

    void saveRecord(FeedbackAnalysisResult result, String businessRequestId, String feedback);
}
