package com.example.courseService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/proctoring")
public class ProctoringController {

    @PostMapping("/analyze-frame")
    public ResponseEntity<ProctoringResponse> analyzeFrame(@RequestBody AnalyzeFrameRequest request) {
        // ...implementation...
    }

    @GetMapping("/sessions/{sessionId}/logs")
    public ResponseEntity<List<ProctoringLogResponse>> getProctoringLogs(
            @PathVariable Long sessionId,
            @RequestParam(required = false) String logType) {
        // ...implementation...
    }

    @GetMapping("/sessions/{sessionId}/summary")
    public ResponseEntity<ProctoringSummaryResponse> getProctoringSummary(@PathVariable Long sessionId) {
        // ...implementation...
    }
}
