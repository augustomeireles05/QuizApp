package org.example.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.dto.UserProgressResponse;
import org.example.entity.Attempt;
import org.example.entity.UserProgress;
import org.example.repository.AttemptRepository;
import org.example.repository.UserProgressRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProgressService {

    private final UserProgressRepository userProgressRepository;
    private final AttemptRepository attemptRepository;

    @Transactional
    public void updateProgress(Long userId, double latestPercentage) {
        UserProgress progress = userProgressRepository.findByUserId(userId)
                .orElseGet(() -> {
                    UserProgress newProgress = new UserProgress();
                    newProgress.setUserId(userId);
                    newProgress.setCompletedQuizzes(0);
                    newProgress.setTotalAttempts(0);
                    newProgress.setAverageScore(0.0);
                    return newProgress;
                });

        List<Attempt> attempts = attemptRepository.findByUserId(userId);

        double average = attempts.stream()
                .mapToDouble(Attempt::getPercentage)
                .average()
                .orElse(latestPercentage);

        progress.setTotalAttempts(attempts.size());
        progress.setCompletedQuizzes(progress.getCompletedQuizzes() + 1);
        progress.setAverageScore(average);
        progress.setLastAttemptAt(LocalDateTime.now());

        userProgressRepository.save(progress);
    }

    public UserProgressResponse getProgress(Long userId) {
        UserProgress progress = userProgressRepository.findByUserId(userId)
                .orElseGet(() -> {
                    UserProgress emptyProgress = new UserProgress();
                    emptyProgress.setUserId(userId);
                    emptyProgress.setCompletedQuizzes(0);
                    emptyProgress.setTotalAttempts(0);
                    emptyProgress.setAverageScore(0.0);
                    emptyProgress.setLastAttemptAt(null);
                    return emptyProgress;
                });

        return new UserProgressResponse(
                progress.getUserId(),
                progress.getCompletedQuizzes(),
                progress.getTotalAttempts(),
                progress.getAverageScore(),
                progress.getLastAttemptAt()
        );
    }
}