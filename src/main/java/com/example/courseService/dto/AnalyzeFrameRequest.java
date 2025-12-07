package com.example.courseService.dto;

import lombok.Data;

@Data
public class AnalyzeFrameRequest {
    private Long sessionId;
    private Long answerId;
    private String frameBase64;
    private String timestamp;
}
