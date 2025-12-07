package com.example.courseService.dto;

import lombok.Data;

@Data
public class SubmitAnswerRequest {
    private Long answerId;
    private String transcript;
    private String videoUrl;
    private Integer timeTakenSeconds;
}
