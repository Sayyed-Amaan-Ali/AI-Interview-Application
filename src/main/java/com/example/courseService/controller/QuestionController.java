package com.example.courseService.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions/{sessionId}/questions")
public class QuestionController {

    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getQuestions(@PathVariable Long sessionId) {
        // ...implementation...
    }

    @GetMapping("/{questionNumber}")
    public ResponseEntity<QuestionResponse> getQuestion(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber) {
        // ...implementation...
    }

    @PostMapping("/{questionNumber}/start")
    public ResponseEntity<AnswerResponse> startAnswer(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber) {
        // ...implementation...
    }

    @PostMapping("/{questionNumber}/submit")
    public ResponseEntity<AnswerResponse> submitAnswer(
            @PathVariable Long sessionId,
            @PathVariable Integer questionNumber,
            @RequestBody SubmitAnswerRequest request) {
        // ...implementation...
    }
}
