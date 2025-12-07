package com.example.courseService.dto;

import java.util.List;

public class ProctoringResponse {
    private String status;
    private List<ProctoringAlert> alerts;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ProctoringAlert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<ProctoringAlert> alerts) {
        this.alerts = alerts;
    }
}
