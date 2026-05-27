package org.example.dto;

import java.util.List;

public record CreateQuestionRequest(
        String text,
        Integer points,
        List<CreateAnswerOptionRequest> options
) {
}