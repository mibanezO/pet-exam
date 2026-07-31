package com.example.petexam.controller;

import com.example.petexam.model.PetStatus;
import com.example.petexam.model.GetPetResponse;
import com.example.petexam.model.PostPetRequest;
import com.example.petexam.model.PostPetResponse;
import com.example.petexam.exception.PetCreationException;
import com.example.petexam.exception.PetNotFoundException;
import com.example.petexam.service.PetService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PetController.class)
class PetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PetService petService;

    @Test
    void shouldGetPetById() throws Exception {
        Long petId = 1L;
        GetPetResponse mockResponse = GetPetResponse.builder()
                .id(petId)
                .name("Fido")
                .status(PetStatus.available)
                .build();

        when(petService.getPetById(petId)).thenReturn(mockResponse);

        mockMvc.perform(get("/pet/{petId}", petId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(petId))
                .andExpect(jsonPath("$.name").value("Fido"))
                .andExpect(jsonPath("$.status").value("available"));
    }

    @Test
    void shouldPostPet() throws Exception {
        PostPetRequest request = PostPetRequest.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        PostPetResponse mockResponse = PostPetResponse.builder()
                .name("Max")
                .status(PetStatus.available)
                .transactionId("txn-12345")
                .dateCreated(LocalDateTime.now())
                .build();

        when(petService.postPet(any(PostPetRequest.class))).thenReturn(mockResponse);

        mockMvc.perform(post("/pet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Max"))
                .andExpect(jsonPath("$.status").value("available"))
                .andExpect(jsonPath("$.transactionId").value("txn-12345"))
                .andExpect(jsonPath("$.dateCreated").value(notNullValue()));
    }

    @Test
    void shouldReturn404WhenPetNotFoundExceptionIsThrown() throws Exception {
        Long petId = 999L;
        when(petService.getPetById(petId)).thenThrow(new PetNotFoundException(petId));

        mockMvc.perform(get("/pet/{petId}", petId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorMessage").value("Pet with ID [999] not found"))
                .andExpect(jsonPath("$.responseTime").value(notNullValue()));
    }

    @Test
    void shouldReturn422WhenPetCreationExceptionIsThrown() throws Exception {
        PostPetRequest request = PostPetRequest.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        when(petService.postPet(any(PostPetRequest.class))).thenThrow(new PetCreationException());

        mockMvc.perform(post("/pet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.errorMessage").value("Could not create pet"))
                .andExpect(jsonPath("$.responseTime").value(notNullValue()));
    }

    @Test
    void shouldReturn422WhenHttpMessageNotReadableExceptionIsThrown() throws Exception {
        String invalidJson = "{\"id\": 1, \"status\": \"INVALID_STATUS\"}";

        mockMvc.perform(post("/pet")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.errorMessage").value(notNullValue()))
                .andExpect(jsonPath("$.responseTime").value(notNullValue()));
    }

    @Test
    void shouldReturn500WhenGenericExceptionIsThrown() throws Exception {
        Long petId = 1L;
        when(petService.getPetById(petId)).thenThrow(new RuntimeException("Unexpected error"));

        mockMvc.perform(get("/pet/{petId}", petId))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.errorMessage").value("The server could not process your request"))
                .andExpect(jsonPath("$.responseTime").value(notNullValue()));
    }

}