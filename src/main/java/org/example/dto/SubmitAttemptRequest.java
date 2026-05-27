package org.example.dto;

import java.util.List;

public record SubmitAttemptRequest(
        Long userId,
        Long quizId,
        List<SubmitAnswerRequest> answers
) {
}
