package com.example.courseService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuestionResponse {
    private Long questionId;
    private Integer questionNumber;
    private String questionText;
    private String category;
    private String difficulty;
}
