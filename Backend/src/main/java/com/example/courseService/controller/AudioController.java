package com.example.courseService.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.courseService.service.AudioTranscriptionService;
import com.example.courseService.dto.TranscriptionResponse;

@RestController
@RequestMapping("/api/v1/audio")
public class AudioController {

    @Autowired
    private AudioTranscriptionService audioTranscriptionService;

    @Operation(summary = "Transcribe audio file", description = "Uploads an audio file and returns its transcription.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transcription successful",
                content = @Content(schema = @Schema(implementation = TranscriptionResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error processing audio file")
    })
    @PostMapping("/transcribe")
    public ResponseEntity<TranscriptionResponse> transcribeAudio(
            @RequestParam("sessionId") Long sessionId,
            @RequestParam("answerId") Long answerId,
            @RequestParam("audio") MultipartFile audioFile) {
        try {
            String transcription = audioTranscriptionService.transcribe(audioFile);
            TranscriptionResponse response = new TranscriptionResponse(sessionId, answerId, transcription);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new TranscriptionResponse("Error processing audio file"));
        }
    }
}
