package org.example.config;

import lombok.RequiredArgsConstructor;
import org.example.entity.AnswerOption;
import org.example.entity.Question;
import org.example.entity.Quiz;
import org.example.repository.QuizRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final QuizRepository quizRepository;

    @Override
    public void run(String... args) {
        if (quizRepository.count() > 0) {
            return;
        }

        Quiz javaQuiz = createQuiz(
                "Java Fundamentals",
                "Basic quiz about Java language fundamentals.",
                List.of(
                        createQuestion(
                                "What is JVM?",
                                10,
                                List.of(
                                        createOption("Java Virtual Machine", true),
                                        createOption("Java Visual Manager", false),
                                        createOption("Java Variable Method", false),
                                        createOption("Java Version Module", false)
                                )
                        ),
                        createQuestion(
                                "Which keyword is used to inherit a class in Java?",
                                10,
                                List.of(
                                        createOption("extends", true),
                                        createOption("implements", false),
                                        createOption("inherits", false),
                                        createOption("super", false)
                                )
                        ),
                        createQuestion(
                                "Which collection does not allow duplicate values?",
                                10,
                                List.of(
                                        createOption("Set", true),
                                        createOption("List", false),
                                        createOption("Queue", false),
                                        createOption("ArrayList", false)
                                )
                        ),
                        createQuestion(
                                "What is the default value of a boolean field in Java?",
                                10,
                                List.of(
                                        createOption("false", true),
                                        createOption("true", false),
                                        createOption("null", false),
                                        createOption("0", false)
                                )
                        ),
                        createQuestion(
                                "Which exception is unchecked?",
                                10,
                                List.of(
                                        createOption("NullPointerException", true),
                                        createOption("IOException", false),
                                        createOption("SQLException", false),
                                        createOption("FileNotFoundException", false)
                                )
                        )
                )
        );

        Quiz springQuiz = createQuiz(
                "Spring Boot Basics",
                "Basic quiz about Spring Boot and REST APIs.",
                List.of(
                        createQuestion(
                                "Which annotation marks a class as a REST controller?",
                                10,
                                List.of(
                                        createOption("@RestController", true),
                                        createOption("@Service", false),
                                        createOption("@Repository", false),
                                        createOption("@Entity", false)
                                )
                        ),
                        createQuestion(
                                "Which annotation is used to inject dependencies through constructor with Lombok?",
                                10,
                                List.of(
                                        createOption("@RequiredArgsConstructor", true),
                                        createOption("@AutowiredConstructor", false),
                                        createOption("@InjectArgs", false),
                                        createOption("@ConstructorBean", false)
                                )
                        ),
                        createQuestion(
                                "Which Spring module is commonly used for database repositories?",
                                10,
                                List.of(
                                        createOption("Spring Data JPA", true),
                                        createOption("Spring Security", false),
                                        createOption("Spring Batch", false),
                                        createOption("Spring Cloud Gateway", false)
                                )
                        ),
                        createQuestion(
                                "Which annotation maps an HTTP POST endpoint?",
                                10,
                                List.of(
                                        createOption("@PostMapping", true),
                                        createOption("@GetMapping", false),
                                        createOption("@PutOnly", false),
                                        createOption("@HttpPost", false)
                                )
                        ),
                        createQuestion(
                                "Which file usually stores Spring Boot application configuration?",
                                10,
                                List.of(
                                        createOption("application.properties or application.yml", true),
                                        createOption("pom.lock", false),
                                        createOption("spring.config.js", false),
                                        createOption("boot.xml", false)
                                )
                        )
                )
        );

        quizRepository.saveAll(List.of(javaQuiz, springQuiz));
    }

    private Quiz createQuiz(String title, String description, List<Question> questions) {
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setDescription(description);
        quiz.setActive(true);

        questions.forEach(question -> {
            question.setQuiz(quiz);
            question.getOptions().forEach(option -> option.setQuestion(question));
        });

        quiz.setQuestions(questions);

        return quiz;
    }

    private Question createQuestion(String text, Integer points, List<AnswerOption> options) {
        Question question = new Question();
        question.setText(text);
        question.setPoints(points);
        question.setOptions(options);

        return question;
    }

    private AnswerOption createOption(String text, boolean correct) {
        AnswerOption option = new AnswerOption();
        option.setText(text);
        option.setCorrect(correct);

        return option;
    }
}
