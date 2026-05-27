package org.example.service;

import org.example.dto.AttemptResultResponse;
import org.example.dto.SubmitAnswerRequest;
import org.example.dto.SubmitAttemptRequest;
import org.example.entity.AnswerOption;
import org.example.entity.Attempt;
import org.example.entity.Question;
import org.example.entity.Quiz;
import org.example.repository.AnswerOptionRepository;
import org.example.repository.AttemptRepository;
import org.example.repository.QuestionRepository;
import org.example.repository.QuizRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AttemptServiceTest {

    @Mock
    private QuizRepository quizRepository;

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private AnswerOptionRepository answerOptionRepository;

    @Mock
    private AttemptRepository attemptRepository;

    @Mock
    private ScoringService scoringService;

    @Mock
    private FeedbackService feedbackService;

    @Mock
    private UserProgressService userProgressService;

    @Mock
    private EmailNotificationService emailNotificationService;

    @InjectMocks
    private AttemptService attemptService;

    @Test
    @DisplayName("Should submit attempt, calculate score, update progress and send notification")
    void shouldSubmitAttemptSuccessfully() {
        Long userId = 1L;
        Long quizId = 10L;
        Long questionId = 100L;
        Long optionId = 1000L;

        Quiz quiz = new Quiz();
        quiz.setId(quizId);

        Question question = new Question();
        question.setId(questionId);
        question.setPoints(10);

        AnswerOption option = new AnswerOption();
        option.setId(optionId);
        option.setCorrect(true);

        SubmitAttemptRequest request = new SubmitAttemptRequest(
                userId,
                quizId,
                List.of(new SubmitAnswerRequest(questionId, optionId))
        );

        Attempt savedAttempt = new Attempt();
        savedAttempt.setId(99L);

        when(quizRepository.findById(quizId)).thenReturn(Optional.of(quiz));
        when(questionRepository.findByQuizId(quizId)).thenReturn(List.of(question));
        when(questionRepository.findById(questionId)).thenReturn(Optional.of(question));
        when(answerOptionRepository.findById(optionId)).thenReturn(Optional.of(option));
        when(scoringService.calculateScore(anyList())).thenReturn(10);
        when(scoringService.calculateMaxScore(anyList())).thenReturn(10);
        when(scoringService.calculatePercentage(10, 10)).thenReturn(100.0);
        when(feedbackService.generateFeedback(100.0)).thenReturn("Excellent performance!");
        when(attemptRepository.save(any(Attempt.class))).thenReturn(savedAttempt);

        AttemptResultResponse response = attemptService.submitAttempt(request);

        assertEquals(99L, response.attemptId());
        assertEquals(quizId, response.quizId());
        assertEquals(userId, response.userId());
        assertEquals(10, response.totalScore());
        assertEquals(10, response.maxScore());
        assertEquals(100.0, response.percentage());
        assertEquals("Excellent performance!", response.feedback());

        verify(userProgressService).updateProgress(userId, 100.0);
        verify(emailNotificationService).sendAttemptResultEmail(userId, quizId, 100.0);
    }
}