# Chat History - Quiz App REST API

## Project
**Name:** quizapp  
**Stack:** Java 17, Spring Boot, Spring Data JPA, H2, Lombok, JUnit 5, Mockito

---

## Goal

Build a Java Spring Boot REST API for a Quiz App.

The application must manage:

- Quizzes
- Questions
- Answer options
- Attempts
- Scoring
- Feedback
- User progress
- Mocked asynchronous email notifications

---

## Architecture Suggested

The project follows a simple clean architecture:

```txt
org.example
│
├── config
│   ├── AsyncConfig.java
│   └── DataLoader.java
│
├── controller
│   ├── QuizController.java
│   ├── QuestionController.java
│   ├── AttemptController.java
│   └── UserProgressController.java
│
├── dto
│   ├── CreateQuizRequest.java
│   ├── CreateQuestionRequest.java
│   ├── CreateAnswerOptionRequest.java
│   ├── SubmitAttemptRequest.java
│   ├── SubmitAnswerRequest.java
│   ├── AttemptResultResponse.java
│   └── UserProgressResponse.java
│
├── entity
│   ├── Quiz.java
│   ├── Question.java
│   ├── AnswerOption.java
│   ├── Attempt.java
│   ├── AttemptAnswer.java
│   └── UserProgress.java
│
├── repository
│   ├── QuizRepository.java
│   ├── QuestionRepository.java
│   ├── AnswerOptionRepository.java
│   ├── AttemptRepository.java
│   └── UserProgressRepository.java
│
├── service
│   ├── QuizService.java
│   ├── QuestionService.java
│   ├── AttemptService.java
│   ├── ScoringService.java
│   ├── FeedbackService.java
│   ├── UserProgressService.java
│   └── EmailNotificationService.java
│
└── QuizAppApplication.java
```

---

## Maven Dependencies

The `pom.xml` should include:

```txt
spring-boot-starter-web
spring-boot-starter-data-jpa
spring-boot-starter-validation
h2
lombok
spring-boot-starter-test
spring-boot-maven-plugin
```

---

## Main Endpoints

```txt
POST   /api/quizzes
GET    /api/quizzes
GET    /api/quizzes/{id}

POST   /api/quizzes/{quizId}/questions

POST   /api/attempts

GET    /api/users/{userId}/progress
```

---

## UserProgressResponse

Created as a Java record:

```java
package org.example.dto;

import java.time.LocalDateTime;

public record UserProgressResponse(
        Long userId,
        Integer completedQuizzes,
        Integer totalAttempts,
        Double averageScore,
        LocalDateTime lastAttemptAt
) {
}
```

---

## UserProgressService - getProgress Method

The controller calls:

```java
return ResponseEntity.ok(userProgressService.getProgress(userId));
```

So the service needs this method:

```java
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
```

---

## DataLoader

A `DataLoader` was created to preload:

```txt
2 quizzes
5 questions per quiz
4 answer options per question
1 correct answer per question
```

File path:

```txt
src/main/java/org/example/config/DataLoader.java
```

The loader uses `CommandLineRunner` and checks if there is already data before inserting:

```java
if (quizRepository.count() > 0) {
    return;
}
```

This prevents duplicated data on application restart.

---

## DataLoader Quizzes

### Quiz 1

```txt
Java Fundamentals
```

Questions:

1. What is JVM?
2. Which keyword is used to inherit a class in Java?
3. Which collection does not allow duplicate values?
4. What is the default value of a boolean field in Java?
5. Which exception is unchecked?

### Quiz 2

```txt
Spring Boot Basics
```

Questions:

1. Which annotation marks a class as a REST controller?
2. Which annotation is used to inject dependencies through constructor with Lombok?
3. Which Spring module is commonly used for database repositories?
4. Which annotation maps an HTTP POST endpoint?
5. Which file usually stores Spring Boot application configuration?

---

## Main Business Flow

```txt
POST /api/attempts
        ↓
AttemptController
        ↓
AttemptService
        ↓
Validate quiz, questions and answers
        ↓
ScoringService calculates score
        ↓
FeedbackService generates feedback
        ↓
AttemptRepository saves attempt
        ↓
UserProgressService updates progress
        ↓
EmailNotificationService sends mocked async email
        ↓
Return AttemptResultResponse
```

---

## Test Strategy

Recommended tests:

```txt
ScoringServiceTest
FeedbackServiceTest
AttemptServiceTest
UserProgressServiceTest
QuizServiceTest
QuestionServiceTest
AttemptControllerTest
```

### Unit Tests

Use:

```txt
JUnit 5
Mockito
AssertJ
```

### Controller Tests

Use:

```txt
@WebMvcTest
MockMvc
```

---

## Notes

This project is suitable for:

- Practicing Spring Boot REST APIs
- Preparing for Java backend interviews
- Demonstrating clean architecture
- Showing service separation
- Testing controllers and services
- Simulating async notifications using `@Async`
