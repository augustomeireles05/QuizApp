package org.example.dto;

public record SubmitAnswerRequest(
        Long questionId,
        Long selectedOptionId
) {
}
