package com.example.courseService.Model;

import java.time.LocalDateTime;

public class ProctoringSummary {
    private Long summaryId;
    private Long sessionId;
    private Integer totalFramesAnalyzed;
    private Integer faceVerificationFailures;
    private Integer deviceDetections;
    private Integer gazeAlerts;
    private Integer spoofAlerts;
    private Integer multipleFacesDetected;
    private Integer exceptionsCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Getters and Setters
    public Long getSummaryId() {
        return summaryId;
    }

    public void setSummaryId(Long summaryId) {
        this.summaryId = summaryId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getTotalFramesAnalyzed() {
        return totalFramesAnalyzed;
    }

    public void setTotalFramesAnalyzed(Integer totalFramesAnalyzed) {
        this.totalFramesAnalyzed = totalFramesAnalyzed;
    }

    public Integer getFaceVerificationFailures() {
        return faceVerificationFailures;
    }

    public void setFaceVerificationFailures(Integer faceVerificationFailures) {
        this.faceVerificationFailures = faceVerificationFailures;
    }

    public Integer getDeviceDetections() {
        return deviceDetections;
    }

    public void setDeviceDetections(Integer deviceDetections) {
        this.deviceDetections = deviceDetections;
    }

    public Integer getGazeAlerts() {
        return gazeAlerts;
    }

    public void setGazeAlerts(Integer gazeAlerts) {
        this.gazeAlerts = gazeAlerts;
    }

    public Integer getSpoofAlerts() {
        return spoofAlerts;
    }

    public void setSpoofAlerts(Integer spoofAlerts) {
        this.spoofAlerts = spoofAlerts;
    }

    public Integer getMultipleFacesDetected() {
        return multipleFacesDetected;
    }

    public void setMultipleFacesDetected(Integer multipleFacesDetected) {
        this.multipleFacesDetected = multipleFacesDetected;
    }

    public Integer getExceptionsCount() {
        return exceptionsCount;
    }

    public void setExceptionsCount(Integer exceptionsCount) {
        this.exceptionsCount = exceptionsCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}