package com.tarot.controller;

import com.tarot.dto.DivinationRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class DivinationControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldPerformDivinationSuccessfully() throws Exception {
        DivinationRequest request = new DivinationRequest("zh", "general");

        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.card").exists())
            .andExpect(jsonPath("$.data.position").exists())
            .andExpect(jsonPath("$.data.interpretation").exists())
            .andExpect(jsonPath("$.data.timestamp").exists());
    }

    @Test
    void shouldSupportEnglishLanguage() throws Exception {
        DivinationRequest request = new DivinationRequest("en", "love");

        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.card.nameEn").exists());
    }

    @Test
    void shouldRejectInvalidLanguage() throws Exception {
        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"language\":\"fr\",\"questionType\":\"general\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.code").value("VALIDATION_ERROR"));
    }

    @Test
    void shouldRejectMissingRequestBody() throws Exception {
        mockMvc.perform(post("/api/v1/divination")
                .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isBadRequest());
    }

    @Test
    void shouldGetAllCards() throws Exception {
        mockMvc.perform(get("/api/v1/cards"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data").isArray())
            .andExpect(jsonPath("$.data.length()").value(78));
    }

    @Test
    void shouldGetCardsByMajorArcana() throws Exception {
        mockMvc.perform(get("/api/v1/cards?arcana=major"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.length()").value(22));
    }

    @Test
    void shouldReturnCardById() throws Exception {
        mockMvc.perform(get("/api/v1/cards/fool"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.id").value("fool"))
            .andExpect(jsonPath("$.data.name").value("愚人"));
    }

    @Test
    void shouldReturn404ForNonExistentCard() throws Exception {
        mockMvc.perform(get("/api/v1/cards/nonexistent"))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.code").value("CARD_NOT_FOUND"));
    }
}
