package com.example.petexam.service;

import com.example.petexam.client.PetDTO;
import com.example.petexam.client.PetStoreClient;
import com.example.petexam.model.GetPetResponse;
import com.example.petexam.model.PostPetRequest;
import com.example.petexam.model.PostPetResponse;
import com.example.petexam.exception.PetCreationException;
import com.example.petexam.exception.PetNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PetServiceImpl implements PetService {

    private final PetStoreClient petStoreClient;


    @Override
    public GetPetResponse getPetById(Long petId) {
        PetDTO pet = petStoreClient.getPetById(petId)
                .exceptionally(throwable -> {
            log.error("Error fetching pets", throwable);
            return null;
        }).join();

        if (pet == null) {
            throw new PetNotFoundException(petId);
        }

        log.info("Found pet {}", pet);

        return GetPetResponse.builder()
                .id(pet.getId())
                .name(pet.getName())
                .status(pet.getStatus())
                .build();
    }

    @Override
    public PostPetResponse postPet(PostPetRequest request) {

        PetDTO pet = petStoreClient.postPet(PetDTO.builder()
                        .id(request.getId())
                        .name(request.getName())
                        .status(request.getStatus())
                        .build())
                .exceptionally(throwable -> {
                    log.error("Error creating pet", throwable);
                    return null;
                }).join();

        if (pet == null) {
            throw new PetCreationException();
        }

        log.info("Created pet {}", pet);

        return PostPetResponse.builder()
                .name(pet.getName())
                .status(pet.getStatus())
                .transactionId(UUID.randomUUID().toString())
                .dateCreated(LocalDateTime.now())
                .build();
    }
}
