package org.example.service;

import org.example.entity.AttemptAnswer;
import org.example.entity.Question;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoringService {

    public int calculateScore(List<AttemptAnswer> answers) {
        return answers.stream()
                .filter(AttemptAnswer::isCorrect)
                .mapToInt(answer -> answer.getQuestion().getPoints())
                .sum();
    }

    public int calculateMaxScore(List<Question> questions) {
        return questions.stream()
                .mapToInt(Question::getPoints)
                .sum();
    }

    public double calculatePercentage(int totalScore, int maxScore) {
        if (maxScore == 0) {
            return 0.0;
        }

        return (totalScore * 100.0) / maxScore;
    }
}