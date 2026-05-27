package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.UserProgressResponse;
import org.example.service.UserProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/{userId}/progress")
@RequiredArgsConstructor
public class UserProgressController {

    private final UserProgressService userProgressService;

    @GetMapping
    public ResponseEntity<UserProgressResponse> getProgress(@PathVariable Long userId) {
        return ResponseEntity.ok(userProgressService.getProgress(userId));
    }
}
