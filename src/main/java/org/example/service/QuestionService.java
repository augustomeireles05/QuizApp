package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.CreateQuestionRequest;
import org.example.entity.AnswerOption;
import org.example.entity.Question;
import org.example.entity.Quiz;
import org.example.repository.QuestionRepository;
import org.example.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;

    public Question addQuestion(Long quizId, CreateQuestionRequest request) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found: " + quizId));

        Question question = new Question();
        question.setText(request.text());
        question.setPoints(request.points());
        question.setQuiz(quiz);

        List<AnswerOption> options = request.options().stream()
                .map(optionRequest -> {
                    AnswerOption option = new AnswerOption();
                    option.setText(optionRequest.text());
                    option.setCorrect(optionRequest.correct());
                    option.setQuestion(question);
                    return option;
                })
                .toList();

        question.setOptions(options);

        return questionRepository.save(question);
    }
}
