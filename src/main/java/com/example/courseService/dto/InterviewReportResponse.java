package com.example.courseService.dto;

public class InterviewReportResponse {
    private Long sessionId;
    private String reportName;
    private double technicalScore;
    private double communicationScore;
    private double problemSolvingScore;
    private String status;
    private int errorCode;

    public InterviewReportResponse(Long sessionId, String reportName, double technicalScore, double communicationScore, double problemSolvingScore, String status, int errorCode) {
        this.sessionId = sessionId;
        this.reportName = reportName;
        this.technicalScore = technicalScore;
        this.communicationScore = communicationScore;
        this.problemSolvingScore = problemSolvingScore;
        this.status = status;
        this.errorCode = errorCode;
    }

    // Getters and setters
    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public double getTechnicalScore() {
        return technicalScore;
    }

    public void setTechnicalScore(double technicalScore) {
        this.technicalScore = technicalScore;
    }

    public double getCommunicationScore() {
        return communicationScore;
    }

    public void setCommunicationScore(double communicationScore) {
        this.communicationScore = communicationScore;
    }

    public double getProblemSolvingScore() {
        return problemSolvingScore;
    }

    public void setProblemSolvingScore(double problemSolvingScore) {
        this.problemSolvingScore = problemSolvingScore;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }
}
