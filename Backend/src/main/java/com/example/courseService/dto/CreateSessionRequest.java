package com.example.courseService.dto;

import lombok.Data;

import java.util.Map;

@Data
public class CreateSessionRequest {
    private Long userId;
    private String jobTitle;
    private String jobDescription;
    private Integer experienceYears;
    private Map<String, String> personalDetails;

    // Constructor
    public CreateSessionRequest(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    // Getter
    public String getJobTitle() {
        return jobTitle;
    }

    // Setter
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }
}
