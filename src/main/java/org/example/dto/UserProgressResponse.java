package org.example.dto;

import java.time.LocalDateTime;

public record UserProgressResponse(
        Long userId,
        Integer completedQuizzes,
        Integer totalAttempts,
        Double averageScore,
        LocalDateTime lastAttemptAt
) {
}
