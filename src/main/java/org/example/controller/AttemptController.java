package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AttemptResultResponse;
import org.example.dto.SubmitAttemptRequest;
import org.example.service.AttemptService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/attempts")
@RequiredArgsConstructor
public class AttemptController {

    private final AttemptService attemptService;

    @PostMapping
    public ResponseEntity<AttemptResultResponse> submitAttempt(
            @RequestBody SubmitAttemptRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(attemptService.submitAttempt(request));
    }
}
