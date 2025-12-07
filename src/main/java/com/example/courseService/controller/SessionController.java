package com.example.courseService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions")
public class SessionController {

    @PostMapping
    public ResponseEntity<SessionResponse> createSession(@RequestBody CreateSessionRequest request) {
        // ...implementation...
    }

    @PostMapping("/{sessionId}/reference-image")
    public ResponseEntity<String> uploadReferenceImage(
            @PathVariable Long sessionId,
            @RequestParam("file") MultipartFile file) {
        // ...implementation...
    }

    @PostMapping("/{sessionId}/start")
    public ResponseEntity<SessionResponse> startSession(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<SessionResponse> getSession(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @PostMapping("/{sessionId}/complete")
    public ResponseEntity<Void> completeSession(@PathVariable Long sessionId) {
        // ...implementation...
    }
}
