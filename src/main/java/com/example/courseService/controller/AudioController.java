package com.example.courseService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.courseService.service.AudioTranscriptionService;
import org.springframework.web.multipart.MultipartFile;

import com.example.courseService.dto.TranscriptionResponse;

@RestController
@RequestMapping("/api/v1/audio")
public class AudioController {

    @Autowired
    private AudioTranscriptionService audioTranscriptionService;

    @PostMapping("/transcribe")
    public ResponseEntity<TranscriptionResponse> transcribeAudio(
            @RequestParam("sessionId") Long sessionId,
            @RequestParam("answerId") Long answerId,
            @RequestParam("audio") MultipartFile audioFile) {
        try {
            // Call the transcription service
            String transcription = audioTranscriptionService.transcribe(audioFile);

            // Create a response object
            TranscriptionResponse response = new TranscriptionResponse(sessionId, answerId, transcription);

            // Return the response
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Handle errors
            return ResponseEntity.status(500).body(new TranscriptionResponse("Error processing audio file"));
        }
    }
}
