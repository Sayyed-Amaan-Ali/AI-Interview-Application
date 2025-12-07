package com.example.courseService.dto;

public class TranscriptionResponse {
    private Long sessionId;
    private Long answerId;
    private String transcription;
    private String errorMessage;

    // Constructor for successful response
    public TranscriptionResponse(Long sessionId, Long answerId, String transcription) {
        this.sessionId = sessionId;
        this.answerId = answerId;
        this.transcription = transcription;
        this.errorMessage = null;
    }

    // Constructor for error response
    public TranscriptionResponse(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    // Getters and setters
    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getAnswerId() {
        return answerId;
    }

    public void setAnswerId(Long answerId) {
        this.answerId = answerId;
    }

    public String getTranscription() {
        return transcription;
    }

    public void setTranscription(String transcription) {
        this.transcription = transcription;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
