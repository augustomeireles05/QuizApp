package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AttemptResultResponse;
import org.example.dto.SubmitAnswerRequest;
import org.example.dto.SubmitAttemptRequest;
import org.example.entity.AnswerOption;
import org.example.entity.Attempt;
import org.example.entity.AttemptAnswer;
import org.example.entity.Question;
import org.example.entity.Quiz;
import org.example.repository.AnswerOptionRepository;
import org.example.repository.AttemptRepository;
import org.example.repository.QuestionRepository;
import org.example.repository.QuizRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttemptService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final AnswerOptionRepository answerOptionRepository;
    private final AttemptRepository attemptRepository;
    private final ScoringService scoringService;
    private final FeedbackService feedbackService;
    private final UserProgressService userProgressService;
    private final EmailNotificationService emailNotificationService;

    @Transactional
    public AttemptResultResponse submitAttempt(SubmitAttemptRequest request) {
        Quiz quiz = quizRepository.findById(request.quizId())
                .orElseThrow(() -> new RuntimeException("Quiz not found: " + request.quizId()));

        List<Question> questions = questionRepository.findByQuizId(request.quizId());

        Attempt attempt = new Attempt();
        attempt.setUserId(request.userId());
        attempt.setQuiz(quiz);
        attempt.setSubmittedAt(LocalDateTime.now());

        List<AttemptAnswer> attemptAnswers = request.answers().stream()
                .map(answerRequest -> buildAttemptAnswer(attempt, answerRequest))
                .toList();

        attempt.setAnswers(attemptAnswers);

        int totalScore = scoringService.calculateScore(attemptAnswers);
        int maxScore = scoringService.calculateMaxScore(questions);
        double percentage = scoringService.calculatePercentage(totalScore, maxScore);
        String feedback = feedbackService.generateFeedback(percentage);

        attempt.setTotalScore(totalScore);
        attempt.setMaxScore(maxScore);
        attempt.setPercentage(percentage);
        attempt.setFeedback(feedback);

        Attempt savedAttempt = attemptRepository.save(attempt);

        userProgressService.updateProgress(request.userId(), percentage);

        emailNotificationService.sendAttemptResultEmail(
                request.userId(),
                request.quizId(),
                percentage
        );

        return new AttemptResultResponse(
                savedAttempt.getId(),
                quiz.getId(),
                request.userId(),
                totalScore,
                maxScore,
                percentage,
                feedback
        );
    }

    private AttemptAnswer buildAttemptAnswer(Attempt attempt, SubmitAnswerRequest answerRequest) {
        Question question = questionRepository.findById(answerRequest.questionId())
                .orElseThrow(() -> new RuntimeException("Question not found: " + answerRequest.questionId()));

        AnswerOption selectedOption = answerOptionRepository.findById(answerRequest.selectedOptionId())
                .orElseThrow(() -> new RuntimeException("Answer option not found: " + answerRequest.selectedOptionId()));

        AttemptAnswer attemptAnswer = new AttemptAnswer();
        attemptAnswer.setAttempt(attempt);
        attemptAnswer.setQuestion(question);
        attemptAnswer.setSelectedOption(selectedOption);
        attemptAnswer.setCorrect(selectedOption.isCorrect());

        return attemptAnswer;
    }
}
