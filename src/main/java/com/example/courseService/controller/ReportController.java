package com.example.courseService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    @PostMapping("/sessions/{sessionId}/generate")
    public ResponseEntity<Void> generateReport(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @GetMapping("/sessions/{sessionId}/status")
    public ResponseEntity<ReportStatusResponse> getReportStatus(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<InterviewReportResponse> getReport(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @GetMapping("/sessions/{sessionId}/download")
    public ResponseEntity<byte[]> downloadReport(@PathVariable Long sessionId) {
        // ...implementation...
    }
}
