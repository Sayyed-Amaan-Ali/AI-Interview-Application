package com.example.courseService.dto;

public class ProctoringLogResponse {
    private Long id;
    private Long sessionId;
    private String logType;
    private String message;

    public ProctoringLogResponse(Long id, Long sessionId, String logType, String message) {
        this.id = id;
        this.sessionId = sessionId;
        this.logType = logType;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getLogType() {
        return logType;
    }

    public void setLogType(String logType) {
        this.logType = logType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
