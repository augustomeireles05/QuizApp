package org.example.service;

import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    public String generateFeedback(double percentage) {
        if (percentage >= 90) {
            return "Excellent performance!";
        }

        if (percentage >= 70) {
            return "Good job! Keep practicing.";
        }

        if (percentage >= 50) {
            return "You passed, but there is room for improvement.";
        }

        return "You need to review the topic and try again.";
    }
}
