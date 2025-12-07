package com.example.courseService.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.courseService.dto.AnalyzeFrameRequest;
import com.example.courseService.dto.ProctoringAlert;
import com.example.courseService.dto.ProctoringResponse;
import com.example.courseService.dto.ProctoringLogResponse;
import com.example.courseService.dto.ProctoringSummaryResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/proctoring")
public class ProctoringController {

    @Operation(summary = "Analyze a frame", description = "Analyzes a frame for proctoring alerts.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Frame analyzed successfully",
                content = @Content(schema = @Schema(implementation = ProctoringResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid frame data")
    })
    @PostMapping("/analyze-frame")
    public ResponseEntity<ProctoringResponse> analyzeFrame(@RequestBody AnalyzeFrameRequest request) {
        ProctoringResponse response = new ProctoringResponse();
        if (request.getFrameBase64() == null || request.getFrameBase64().isEmpty()) {
            response.setStatus("error");
            response.setAlerts(List.of(new ProctoringAlert("FRAME_EMPTY", "LOW", "Frame data is missing")));
        } else {
            response.setStatus("ok");
            response.setAlerts(List.of());
        }
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get proctoring logs", description = "Fetches proctoring logs for a session.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Logs retrieved successfully",
                content = @Content(schema = @Schema(implementation = ProctoringLogResponse.class)))
    })
    @GetMapping("/sessions/{sessionId}/logs")
    public ResponseEntity<List<ProctoringLogResponse>> getProctoringLogs(
            @PathVariable Long sessionId,
            @RequestParam(required = false) String logType) {
        List<ProctoringLogResponse> logs = List.of(
                new ProctoringLogResponse(1L, sessionId, "INFO", "Log entry example")
        );
        return ResponseEntity.ok(logs);
    }

    @Operation(summary = "Get proctoring summary", description = "Fetches the proctoring summary for a session.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Summary retrieved successfully",
                content = @Content(schema = @Schema(implementation = ProctoringSummaryResponse.class)))
    })
    @GetMapping("/sessions/{sessionId}/summary")
    public ResponseEntity<ProctoringSummaryResponse> getProctoringSummary(@PathVariable Long sessionId) {
        ProctoringSummaryResponse summary = new ProctoringSummaryResponse(100, 5, 2, 3, 1);
        return ResponseEntity.ok(summary);
    }
}
