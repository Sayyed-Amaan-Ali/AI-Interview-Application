package com.example.courseService.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QuestionEvaluationResponse {
    private Integer questionNumber;
    private String questionText;
    private String userAnswer;
    private BigDecimal score;
    private String feedback;
    private String strengths;
    private String improvements;
}
