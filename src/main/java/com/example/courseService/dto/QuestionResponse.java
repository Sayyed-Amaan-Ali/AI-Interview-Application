package com.example.courseService.dto;

import lombok.Data;

@Data
public class QuestionResponse {
    private Long questionId;
    private Integer questionNumber;
    private String questionText;
    private String category;
    private String difficulty;
}
