package com.example.courseService.dto;

import lombok.Data;

@Data
public class ProctoringSummaryResponse {
    private Integer totalFramesAnalyzed;
    private Integer faceVerificationFailures;
    private Integer deviceDetections;
    private Integer gazeAlerts;
    private Integer spoofAlerts;
    private Integer multipleFacesDetected;
}
