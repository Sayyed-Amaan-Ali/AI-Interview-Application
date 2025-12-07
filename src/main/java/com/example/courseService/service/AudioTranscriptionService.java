package com.example.courseService.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;

@Service
public class AudioTranscriptionService {

    public String transcribe(MultipartFile audioFile) {
        String whisperApiUrl = "https://api.openai.com/v1/audio/transcriptions"; // Replace with actual Whisper API URL
        String apiKey = "your-api-key"; // Replace with your OpenAI API key

        try {
            // Create HTTP headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);
            headers.setBearerAuth(apiKey);

            // Create the request body
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", new MultipartInputStreamFileResource(audioFile.getInputStream(), audioFile.getOriginalFilename()));
            body.add("model", "whisper-1"); // Specify the Whisper model

            // Build the HTTP entity
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            // Send the request
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                whisperApiUrl,
                HttpMethod.POST,
                requestEntity,
                String.class
            );

            // Return the transcription text
            return response.getBody();
        } catch (IOException e) {
            throw new RuntimeException("Failed to process the audio file", e);
        }
    }

    // Helper class to handle MultipartFile as a resource
    private static class MultipartInputStreamFileResource extends org.springframework.core.io.InputStreamResource {
        private final String filename;

        public MultipartInputStreamFileResource(java.io.InputStream inputStream, String filename) {
            super(inputStream);
            this.filename = filename;
        }

        @Override
        public String getFilename() {
            return this.filename;
        }
    }
}
