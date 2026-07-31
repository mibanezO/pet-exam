package com.example.petexam.service;

import com.example.petexam.client.PetDTO;
import com.example.petexam.model.PetStatus;
import com.example.petexam.client.PetStoreClient;
import com.example.petexam.model.GetPetResponse;
import com.example.petexam.model.PostPetRequest;
import com.example.petexam.model.PostPetResponse;
import com.example.petexam.exception.PetCreationException;
import com.example.petexam.exception.PetNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceImplTest {

    @InjectMocks
    private PetServiceImpl petService;

    @Mock
    private PetStoreClient petStoreClient;

    @Test
    void shouldGetPetById() {
        Long petId = 1L;
        PetDTO petDTO = PetDTO.builder()
                .id(petId)
                .name("Fido")
                .status(PetStatus.available)
                .build();

        when(petStoreClient.getPetById(petId))
                .thenReturn(CompletableFuture.completedFuture(petDTO));

        GetPetResponse response = petService.getPetById(petId);

        assertNotNull(response);
        assertEquals(petId, response.getId());
        assertEquals("Fido", response.getName());
        assertEquals(PetStatus.available, response.getStatus());

        verify(petStoreClient, times(1)).getPetById(petId);
    }

    @Test
    void shouldThrowNotFoundIfNoPetById() {
        Long petId = 1L;

        when(petStoreClient.getPetById(petId))
                .thenReturn(CompletableFuture.completedFuture(null));

        PetNotFoundException exception = assertThrows(
                PetNotFoundException.class,
                () -> petService.getPetById(petId)
        );

        assertEquals("Pet with ID [1] not found", exception.getMessage());
        verify(petStoreClient, times(1)).getPetById(petId);
    }

    @Test
    void shouldThrowNotFoundIfPetStoreClientFails() {
        Long petId = 1L;

        when(petStoreClient.getPetById(petId))
                .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Client error")));

        PetNotFoundException exception = assertThrows(
                PetNotFoundException.class,
                () -> petService.getPetById(petId)
        );

        assertEquals("Pet with ID [1] not found", exception.getMessage());
        verify(petStoreClient, times(1)).getPetById(petId);
    }

    @Test
    void shouldPostPet() {
        PostPetRequest request = PostPetRequest.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        PetDTO createdPet = PetDTO.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        when(petStoreClient.postPet(any(PetDTO.class)))
                .thenReturn(CompletableFuture.completedFuture(createdPet));

        PostPetResponse response = petService.postPet(request);

        assertNotNull(response);
        assertEquals("Max", response.getName());
        assertEquals(PetStatus.available, response.getStatus());
        assertNotNull(response.getTransactionId());
        assertNotNull(response.getDateCreated());

        verify(petStoreClient, times(1)).postPet(any(PetDTO.class));
    }

    @Test
    void shouldThrowPetCreationExceptionIfNoPetCreated() {
        PostPetRequest request = PostPetRequest.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        when(petStoreClient.postPet(any(PetDTO.class)))
                .thenReturn(CompletableFuture.completedFuture(null));

        PetCreationException exception = assertThrows(
                PetCreationException.class,
                () -> petService.postPet(request)
        );

        assertEquals("Could not create pet", exception.getMessage());
        verify(petStoreClient, times(1)).postPet(any(PetDTO.class));
    }

    @Test
    void shouldThrowPetCreationExceptionIfPetStoreClientFails() {
        PostPetRequest request = PostPetRequest.builder()
                .id(100L)
                .name("Max")
                .status(PetStatus.available)
                .build();

        when(petStoreClient.postPet(any(PetDTO.class)))
                .thenReturn(CompletableFuture.failedFuture(new RuntimeException("Client error")));

        PetCreationException exception = assertThrows(
                PetCreationException.class,
                () -> petService.postPet(request)
        );

        assertEquals("Could not create pet", exception.getMessage());
        verify(petStoreClient, times(1)).postPet(any(PetDTO.class));
    }
}