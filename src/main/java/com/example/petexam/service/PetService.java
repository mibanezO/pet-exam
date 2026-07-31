package com.example.petexam.service;

import com.example.petexam.model.GetPetResponse;
import com.example.petexam.model.PostPetRequest;
import com.example.petexam.model.PostPetResponse;

public interface PetService {

    GetPetResponse getPetById(Long petId);

    PostPetResponse postPet(PostPetRequest request);

}
