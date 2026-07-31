package com.example.petexam.controller;

import com.example.petexam.model.GetPetResponse;
import com.example.petexam.model.PostPetRequest;
import com.example.petexam.model.PostPetResponse;
import com.example.petexam.service.PetService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pet")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @GetMapping("/{petId}")
    public GetPetResponse getPetById(@PathVariable Long petId) {
        return petService.getPetById(petId);
    }

    @PostMapping
    public PostPetResponse postPet(@RequestBody PostPetRequest request) {
        return petService.postPet(request);
    }

}
