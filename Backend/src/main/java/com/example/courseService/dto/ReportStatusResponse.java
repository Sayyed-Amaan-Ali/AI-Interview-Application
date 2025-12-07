package com.example.courseService.dto;

public class ReportStatusResponse {
    private Long sessionId;
    private String status;
    private int progress;

    public ReportStatusResponse(Long sessionId, String status, int progress) {
        this.sessionId = sessionId;
        this.status = status;
        this.progress = progress;
    }

    // Getters and setters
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

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }
}
