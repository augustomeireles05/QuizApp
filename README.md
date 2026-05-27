# Quiz App REST API

A simple Java Spring Boot REST API for a Quiz App.

The application manages quizzes, questions, answer options, user attempts, scoring, feedback, user progress, and mocked asynchronous email notifications.

---

## Technologies

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Bean Validation
- Lombok
- JUnit 5
- Mockito
- MockMvc

---

## Features

- Create quizzes
- List quizzes
- Find quiz by ID
- Add questions to quizzes
- Add answer options to questions
- Submit quiz attempts
- Calculate score
- Generate feedback based on score
- Track user progress
- Send mocked asynchronous email notification after attempt submission
- Preload sample data using `DataLoader`

---

## Project Structure

```txt
src/main/java/org/example
│
├── QuizAppApplication.java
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
└── service
    ├── QuizService.java
    ├── QuestionService.java
    ├── AttemptService.java
    ├── ScoringService.java
    ├── FeedbackService.java
    ├── UserProgressService.java
    └── EmailNotificationService.java
```

---

## Main Application Class

```java
package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QuizAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(QuizAppApplication.class, args);
    }
}
```

---

## Maven Dependencies

The project uses the following main dependencies:

```txt
spring-boot-starter-web
spring-boot-starter-data-jpa
spring-boot-starter-validation
h2
lombok
spring-boot-starter-test
```

---

## Application Configuration

Create the file:

```txt
src/main/resources/application.yml
```

Example:

```yaml
server:
  port: 8080

spring:
  application:
    name: quizapp

  datasource:
    url: jdbc:h2:mem:quizappdb
    driver-class-name: org.h2.Driver
    username: sa
    password:

  h2:
    console:
      enabled: true
      path: /h2-console

  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true

logging:
  level:
    root: INFO
    org.example: DEBUG
    org.hibernate.SQL: DEBUG
    org.hibernate.orm.jdbc.bind: TRACE
```

---

## Running the Application

From the project root, run:

```bash
mvn spring-boot:run
```

The API will be available at:

```txt
http://localhost:8080
```

---

## H2 Database Console

After starting the application, open:

```txt
http://localhost:8080/h2-console
```

Use the following configuration:

```txt
JDBC URL: jdbc:h2:mem:quizappdb
Username: sa
Password:
```

Leave the password empty.

---

## Preloaded Data

The application uses a `DataLoader` to preload sample data when the application starts.

It creates:

```txt
2 quizzes
5 questions per quiz
4 answer options per question
1 correct answer per question
```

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

## API Endpoints

Base URL:

```txt
http://localhost:8080
```

---

## 1. List Quizzes

```http
GET /api/quizzes
```

Example:

```bash
curl -X GET http://localhost:8080/api/quizzes
```

---

## 2. Find Quiz by ID

```http
GET /api/quizzes/{id}
```

Example:

```bash
curl -X GET http://localhost:8080/api/quizzes/1
```

---

## 3. Create Quiz

```http
POST /api/quizzes
Content-Type: application/json
```

Request body:

```json
{
  "title": "Docker Basics",
  "description": "Basic quiz about Docker containers."
}
```

Example:

```bash
curl -X POST http://localhost:8080/api/quizzes \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Docker Basics",
    "description": "Basic quiz about Docker containers."
  }'
```

---

## 4. Add Question to Quiz

```http
POST /api/quizzes/{quizId}/questions
Content-Type: application/json
```

Request body:

```json
{
  "text": "Which command is used to start containers with Docker Compose?",
  "points": 10,
  "options": [
    {
      "text": "docker-compose up",
      "correct": true
    },
    {
      "text": "docker start-compose",
      "correct": false
    },
    {
      "text": "docker run compose",
      "correct": false
    },
    {
      "text": "docker build up",
      "correct": false
    }
  ]
}
```

Example:

```bash
curl -X POST http://localhost:8080/api/quizzes/1/questions \
  -H "Content-Type: application/json" \
  -d '{
    "text": "Which command is used to start containers with Docker Compose?",
    "points": 10,
    "options": [
      {
        "text": "docker-compose up",
        "correct": true
      },
      {
        "text": "docker start-compose",
        "correct": false
      },
      {
        "text": "docker run compose",
        "correct": false
      },
      {
        "text": "docker build up",
        "correct": false
      }
    ]
  }'
```

---

## 5. Submit Quiz Attempt

```http
POST /api/attempts
Content-Type: application/json
```

Request body for the preloaded Java quiz:

```json
{
  "userId": 1,
  "quizId": 1,
  "answers": [
    {
      "questionId": 1,
      "selectedOptionId": 1
    },
    {
      "questionId": 2,
      "selectedOptionId": 5
    },
    {
      "questionId": 3,
      "selectedOptionId": 9
    },
    {
      "questionId": 4,
      "selectedOptionId": 13
    },
    {
      "questionId": 5,
      "selectedOptionId": 17
    }
  ]
}
```

Example:

```bash
curl -X POST http://localhost:8080/api/attempts \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "quizId": 1,
    "answers": [
      {
        "questionId": 1,
        "selectedOptionId": 1
      },
      {
        "questionId": 2,
        "selectedOptionId": 5
      },
      {
        "questionId": 3,
        "selectedOptionId": 9
      },
      {
        "questionId": 4,
        "selectedOptionId": 13
      },
      {
        "questionId": 5,
        "selectedOptionId": 17
      }
    ]
  }'
```

Expected response example:

```json
{
  "attemptId": 1,
  "quizId": 1,
  "userId": 1,
  "totalScore": 50,
  "maxScore": 50,
  "percentage": 100.0,
  "feedback": "Excellent performance!"
}
```

---

## 6. Submit Quiz Attempt with Wrong Answers

```http
POST /api/attempts
Content-Type: application/json
```

Request body:

```json
{
  "userId": 1,
  "quizId": 1,
  "answers": [
    {
      "questionId": 1,
      "selectedOptionId": 2
    },
    {
      "questionId": 2,
      "selectedOptionId": 6
    },
    {
      "questionId": 3,
      "selectedOptionId": 10
    },
    {
      "questionId": 4,
      "selectedOptionId": 14
    },
    {
      "questionId": 5,
      "selectedOptionId": 18
    }
  ]
}
```

---

## 7. Get User Progress

```http
GET /api/users/{userId}/progress
```

Example:

```bash
curl -X GET http://localhost:8080/api/users/1/progress
```

Expected response example:

```json
{
  "userId": 1,
  "completedQuizzes": 1,
  "totalAttempts": 1,
  "averageScore": 100.0,
  "lastAttemptAt": "2026-05-27T18:45:00"
}
```

---

## Business Flow

```txt
POST /api/attempts
        ↓
AttemptController
        ↓
AttemptService
        ↓
Validate quiz, questions and selected options
        ↓
ScoringService calculates total score and percentage
        ↓
FeedbackService generates feedback
        ↓
AttemptRepository saves attempt
        ↓
UserProgressService updates user progress
        ↓
EmailNotificationService sends mocked async email
        ↓
Return AttemptResultResponse
```

---

## Mocked Async Email Notification

The application simulates email notification after an attempt is submitted.

```java
@Service
@Slf4j
public class EmailNotificationService {

    @Async
    public void sendAttemptResultEmail(Long userId, Long quizId, double percentage) {
        log.info("[EMAIL_NOTIFICATION] Mock email sent. userId={}, quizId={}, percentage={}",
                userId, quizId, percentage);
    }
}
```

Async execution is enabled using:

```java
@Configuration
@EnableAsync
public class AsyncConfig {
}
```

---

## Testing

Recommended test classes:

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

Use unit tests for business rules:

- Score calculation
- Feedback generation
- Attempt submission
- User progress update

### Controller Tests

Use `@WebMvcTest` and `MockMvc` to test REST endpoints.

Example:

```java
@WebMvcTest(AttemptController.class)
class AttemptControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AttemptService attemptService;

    @Test
    void shouldSubmitAttempt() throws Exception {
        // test implementation
    }
}
```

---

## Suggested Next Improvements

- Add validation annotations to request DTOs
- Add a global exception handler
- Add PostgreSQL support
- Add authentication with Spring Security
- Add user entity
- Add categories and quiz difficulty levels
- Add pagination to list endpoints
- Add Swagger/OpenAPI documentation
- Add Dockerfile and docker-compose.yml

---

## Status

This project is a clean and simple Spring Boot REST API designed for learning, interviews, and backend portfolio practice.
