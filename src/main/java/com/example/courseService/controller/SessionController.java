package com.example.courseService.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.courseService.dto.CreateSessionRequest;
import com.example.courseService.dto.SessionResponse;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions")
public class SessionController {

    @Operation(summary = "Create a new interview session", description = "Creates a new session for the user with the provided job details.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Session created successfully",
                content = @Content(schema = @Schema(implementation = SessionResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<SessionResponse> createSession(@RequestBody CreateSessionRequest request) {
        SessionResponse session = new SessionResponse(1L, "CREATED", request.getJobTitle(), null, null, null);
        return ResponseEntity.status(HttpStatus.CREATED).body(session);
    }

    @Operation(summary = "Upload reference image", description = "Uploads a reference image for the session.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Image uploaded successfully"),
        @ApiResponse(responseCode = "400", description = "File is empty")
    })
    @PostMapping("/{sessionId}/reference-image")
    public ResponseEntity<String> uploadReferenceImage(
            @PathVariable Long sessionId,
            @RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }
        String url = "https://example.com/images/" + file.getOriginalFilename();
        return ResponseEntity.ok(url);
    }

    @Operation(summary = "Start a session", description = "Marks the session as started.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Session started successfully",
                content = @Content(schema = @Schema(implementation = SessionResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid session ID")
    })
    @PostMapping("/{sessionId}/start")
    public ResponseEntity<SessionResponse> startSession(@PathVariable Long sessionId) {
        if (sessionId == null || sessionId <= 0) {
            return ResponseEntity.badRequest().build();
        }
        SessionResponse session = new SessionResponse(sessionId, "IN_PROGRESS", null, LocalDateTime.now(), null, null);
        return ResponseEntity.ok(session);
    }

    @Operation(summary = "Get session details", description = "Fetches the details of a specific session.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Session details retrieved successfully",
                content = @Content(schema = @Schema(implementation = SessionResponse.class))),
        @ApiResponse(responseCode = "404", description = "Session not found")
    })
    @GetMapping("/{sessionId}")
    public ResponseEntity<SessionResponse> getSession(@PathVariable Long sessionId) {
        SessionResponse session = new SessionResponse(sessionId, "IN_PROGRESS", "Sample Job", LocalDateTime.now(), null, null);
        return ResponseEntity.ok(session);
    }

    @Operation(summary = "Complete a session", description = "Marks the session as completed.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Session completed successfully"),
        @ApiResponse(responseCode = "404", description = "Session not found")
    })
    @PostMapping("/{sessionId}/complete")
    public ResponseEntity<Void> completeSession(@PathVariable Long sessionId) {
        return ResponseEntity.noContent().build();
    }
}
