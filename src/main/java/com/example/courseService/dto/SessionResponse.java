package com.example.courseService.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionResponse {
    private Long sessionId;
    private String status;
    private String jobTitle;
    private List<QuestionResponse> questions;
    private String referenceImageUrl;
    private LocalDateTime startedAt;
    private LocalDateTime endTime;
    private String additionalInfo;

    // Constructor
    public SessionResponse(Long sessionId, String status, String jobTitle, LocalDateTime startedAt, LocalDateTime endTime, String additionalInfo) {
        this.sessionId = sessionId;
        this.status = status;
        this.jobTitle = jobTitle;
        this.startedAt = startedAt;
        this.endTime = endTime;
        this.additionalInfo = additionalInfo;
    }

    // Getters and Setters
    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }
}