package org.example.dto;

public record CreateAnswerOptionRequest(
        String text,
        boolean correct
) {
}