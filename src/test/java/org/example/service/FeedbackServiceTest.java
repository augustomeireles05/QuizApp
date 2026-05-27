package org.example.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    private FeedbackService feedbackService;

    @BeforeEach
    void setUp() {
        feedbackService = new FeedbackService();
    }

    @Test
    @DisplayName("Should return excellent feedback when percentage is greater than or equal to 90")
    void shouldReturnExcellentFeedback() {
        String feedback = feedbackService.generateFeedback(95.0);

        assertEquals("Excellent performance!", feedback);
    }

    @Test
    @DisplayName("Should return review feedback when percentage is lower than 50")
    void shouldReturnReviewFeedback() {
        String feedback = feedbackService.generateFeedback(40.0);

        assertEquals("You need to review the topic and try again.", feedback);
    }
}