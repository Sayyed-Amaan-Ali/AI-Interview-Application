package com.example.courseService.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProctoringResponse {
    private String status;
    private List<ProctoringAlert> alerts;
}
