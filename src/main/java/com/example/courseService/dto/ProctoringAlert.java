package com.example.courseService.dto;

import lombok.Data;

import java.util.Map;

@Data
public class ProctoringAlert {
    private String type;
    private String severity;
    private String message;
    private Map<String, Object> details;
}
