package org.example.controller;

import org.example.dto.AttemptResultResponse;
import org.example.service.AttemptService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.http.RequestEntity.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AttemptController.class)
class AttemptControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AttemptService attemptService;

    @Test
    @DisplayName("Should submit attempt through REST endpoint")
    void shouldSubmitAttempt() throws Exception {
        AttemptResultResponse response = new AttemptResultResponse(
                1L,
                10L,
                99L,
                8,
                10,
                80.0,
                "Good job! Keep practicing."
        );

        when(attemptService.submitAttempt(any()))
                .thenReturn(response);

        mockMvc.perform(post("/api/attempts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "userId": 99,
                                  "quizId": 10,
                                  "answers": [
                                    {
                                      "questionId": 100,
                                      "selectedOptionId": 1001
                                    }
                                  ]
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.attemptId").value(1))
                .andExpect(jsonPath("$.percentage").value(80.0))
                .andExpect(jsonPath("$.feedback").value("Good job! Keep practicing."));
    }
}