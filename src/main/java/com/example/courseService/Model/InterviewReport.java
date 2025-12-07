package com.example.courseService.Model;

import java.time.LocalDateTime;

public class InterviewReport {
    private Long reportId;
    private Long sessionId;
    private Double overallScore;
    private Double technicalRating;
    private Double communicationRating;
    private Double confidenceRating;
    private Integer proctoringViolationsCount;
    private String proctoringStatus;
    private Integer totalTimeTakenSeconds;
    private String summary;
    private String recommendations;
    private LocalDateTime generatedAt;

    // Getters and Setters
    public Long getReportId() {
        return reportId;
    }

    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Double getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(Double overallScore) {
        this.overallScore = overallScore;
    }

    public Double getTechnicalRating() {
        return technicalRating;
    }

    public void setTechnicalRating(Double technicalRating) {
        this.technicalRating = technicalRating;
    }

    public Double getCommunicationRating() {
        return communicationRating;
    }

    public void setCommunicationRating(Double communicationRating) {
        this.communicationRating = communicationRating;
    }

    public Double getConfidenceRating() {
        return confidenceRating;
    }

    public void setConfidenceRating(Double confidenceRating) {
        this.confidenceRating = confidenceRating;
    }

    public Integer getProctoringViolationsCount() {
        return proctoringViolationsCount;
    }

    public void setProctoringViolationsCount(Integer proctoringViolationsCount) {
        this.proctoringViolationsCount = proctoringViolationsCount;
    }

    public String getProctoringStatus() {
        return proctoringStatus;
    }

    public void setProctoringStatus(String proctoringStatus) {
        this.proctoringStatus = proctoringStatus;
    }

    public Integer getTotalTimeTakenSeconds() {
        return totalTimeTakenSeconds;
    }

    public void setTotalTimeTakenSeconds(Integer totalTimeTakenSeconds) {
        this.totalTimeTakenSeconds = totalTimeTakenSeconds;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(LocalDateTime generatedAt) {
        this.generatedAt = generatedAt;
    }
}