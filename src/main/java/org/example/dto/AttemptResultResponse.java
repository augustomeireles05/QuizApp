package org.example.dto;

public record AttemptResultResponse(
        Long attemptId,
        Long quizId,
        Long userId,
        Integer totalScore,
        Integer maxScore,
        Double percentage,
        String feedback
) {
}
