package com.example.courseService.controller;

import org.springframework.http.ContentDisposition; // Added missing import
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.courseService.dto.InterviewReportResponse;
import com.example.courseService.dto.ReportStatusResponse;

import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportController {

    @PostMapping("/sessions/{sessionId}/generate")
    public ResponseEntity<Void> generateReport(@PathVariable Long sessionId) {
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/sessions/{sessionId}/status")
    public ResponseEntity<ReportStatusResponse> getReportStatus(@PathVariable Long sessionId) {
        ReportStatusResponse status = new ReportStatusResponse(sessionId, "READY", 100);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/sessions/{sessionId}")
    public ResponseEntity<InterviewReportResponse> getReport(@PathVariable Long sessionId) {
        InterviewReportResponse report = new InterviewReportResponse(sessionId, "Sample Report", 85.5, 90.0, 80.0, "OK", 0);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/sessions/{sessionId}/download")
    public ResponseEntity<byte[]> downloadReport(@PathVariable Long sessionId) {
        byte[] content = ("Report for session " + sessionId).getBytes(StandardCharsets.UTF_8);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.attachment()
                .filename("report-" + sessionId + ".pdf")
                .build()); // Fixed ContentDisposition usage
        return new ResponseEntity<>(content, headers, HttpStatus.OK);
    }
}
