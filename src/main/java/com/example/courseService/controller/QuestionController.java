package com.example.courseService.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import com.example.courseService.dto.QuestionResponse;
import com.example.courseService.dto.SubmitAnswerRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/questions")
public class QuestionController {

    @Operation(summary = "Get all questions", description = "Fetches all questions for a session.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Questions retrieved successfully",
                content = @Content(schema = @Schema(implementation = QuestionResponse.class)))
    })
    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getQuestions(@PathVariable Long sessionId) {
        List<QuestionResponse> questions = List.of(
                new QuestionResponse(1L, 1, "What is your greatest strength?", "Behavioral", "Easy")
        );
        return ResponseEntity.ok(questions);
    }

    @Operation(summary = "Get a specific question", description = "Fetches a specific question by its number.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Question retrieved successfully",
                content = @Content(schema = @Schema(implementation = QuestionResponse.class))),
        @ApiResponse(responseCode = "404", description = "Question not found")
    })
    @GetMapping("/{questionNumber}")
    public ResponseEntity<QuestionResponse> getQuestion(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber) {
        QuestionResponse question = new QuestionResponse(1L, questionNumber, "Sample question", "Technical", "Medium");
        return ResponseEntity.ok(question);
    }

    @Operation(summary = "Start answering a question", description = "Marks a question as being answered.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Answer started successfully")
    })
    @PostMapping("/{questionNumber}/start")
    public ResponseEntity<AnswerResponse> startAnswer(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber) {
        AnswerResponse response = new AnswerResponse(1L, "STARTED", "Answer started", null, null, null);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Submit an answer", description = "Submits an answer for a specific question.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Answer submitted successfully")
    })
    @PostMapping("/{questionNumber}/submit")
    public ResponseEntity<AnswerResponse> submitAnswer(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber,
            @RequestBody SubmitAnswerRequest request) {
        AnswerResponse response = new AnswerResponse(request.getAnswerId(), "SUBMITTED", "Answer submitted", request.getTranscript(), request.getVideoUrl(), request.getTimeTakenSeconds());
        return ResponseEntity.ok(response);
    }

    // Inner class for AnswerResponse
    private static class AnswerResponse {
        private Long answerId;
        private String status;
        private String message;
        private String transcript;
        private String videoUrl;
        private Integer timeTakenSeconds;

        public AnswerResponse(Long answerId, String status, String message, String transcript, String videoUrl, Integer timeTakenSeconds) {
            this.answerId = answerId;
            this.status = status;
            this.message = message;
            this.transcript = transcript;
            this.videoUrl = videoUrl;
            this.timeTakenSeconds = timeTakenSeconds;
        }

        // Getters and setters
        public Long getAnswerId() {
            return answerId;
        }

        public void setAnswerId(Long answerId) {
            this.answerId = answerId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getTranscript() {
            return transcript;
        }

        public void setTranscript(String transcript) {
            this.transcript = transcript;
        }

        public String getVideoUrl() {
            return videoUrl;
        }

        public void setVideoUrl(String videoUrl) {
            this.videoUrl = videoUrl;
        }

        public Integer getTimeTakenSeconds() {
            return timeTakenSeconds;
        }

        public void setTimeTakenSeconds(Integer timeTakenSeconds) {
            this.timeTakenSeconds = timeTakenSeconds;
        }
    }
}
