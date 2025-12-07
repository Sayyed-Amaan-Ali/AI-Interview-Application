package com.example.courseService.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class SessionResponse {
    private Long sessionId;
    private String status;
    private String jobTitle;
    private List<QuestionResponse> questions;
    private String referenceImageUrl;
    private LocalDateTime startedAt;
}