package com.example.courseService.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class InterviewReportResponse {
    private Long sessionId;
    private BigDecimal overallScore;
    private BigDecimal technicalRating;
    private BigDecimal communicationRating;
    private String proctoringStatus;
    private Integer violationsCount;
    private String summary;
    private String recommendations;
    private List<QuestionEvaluationResponse> questionEvaluations;
    private ProctoringSummaryResponse proctoringSummary;
}
