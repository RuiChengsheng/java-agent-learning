package com.ruics.ai.day07_demo.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@TableName("feedback_analysis_record")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FeedbackAnalysisRecord {

    @TableId("id")
    private Long id;
    @TableField("business_request_id")
    private String businessRequestId;
    @TableField("feedback")
    private String feedback;
    @TableField("category")
    private String category;
    @TableField("sentiment")
    private String sentiment;
    @TableField("severity")
    private String severity;
    @TableField("summary")
    private String summary;
    @TableField("customer_demand")
    private String customerDemand;
    @TableField("suggestions")
    private String suggestions;
    @TableField("possible_causes")
    private String possibleCauses;
    @TableField("created_at")
    private LocalDateTime createdAt;
}
