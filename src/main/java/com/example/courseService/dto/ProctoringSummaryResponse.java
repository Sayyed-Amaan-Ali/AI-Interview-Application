package com.example.courseService.dto;

public class ProctoringSummaryResponse {
    private int totalFrames;
    private int alertsCount;
    private int highSeverityCount;
    private int mediumSeverityCount;
    private int lowSeverityCount;

    public ProctoringSummaryResponse(int totalFrames, int alertsCount, int highSeverityCount, int mediumSeverityCount, int lowSeverityCount) {
        this.totalFrames = totalFrames;
        this.alertsCount = alertsCount;
        this.highSeverityCount = highSeverityCount;
        this.mediumSeverityCount = mediumSeverityCount;
        this.lowSeverityCount = lowSeverityCount;
    }

    public int getTotalFrames() {
        return totalFrames;
    }

    public void setTotalFrames(int totalFrames) {
        this.totalFrames = totalFrames;
    }

    public int getAlertsCount() {
        return alertsCount;
    }

    public void setAlertsCount(int alertsCount) {
        this.alertsCount = alertsCount;
    }

    public int getHighSeverityCount() {
        return highSeverityCount;
    }

    public void setHighSeverityCount(int highSeverityCount) {
        this.highSeverityCount = highSeverityCount;
    }

    public int getMediumSeverityCount() {
        return mediumSeverityCount;
    }

    public void setMediumSeverityCount(int mediumSeverityCount) {
        this.mediumSeverityCount = mediumSeverityCount;
    }

    public int getLowSeverityCount() {
        return lowSeverityCount;
    }

    public void setLowSeverityCount(int lowSeverityCount) {
        this.lowSeverityCount = lowSeverityCount;
    }
}
