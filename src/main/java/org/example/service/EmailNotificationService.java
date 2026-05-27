package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailNotificationService {

    @Async
    public void sendAttemptResultEmail(Long userId, Long quizId, double percentage) {
        log.info("[EMAIL_NOTIFICATION] Mock email sent. userId={}, quizId={}, percentage={}",
                userId, quizId, percentage);
    }
}
