package com.example.petexam.exception;

public class PetNotFoundException extends RuntimeException {

    public PetNotFoundException(Long petId) {
        super(String.format("Pet with ID [%d] not found", petId));
    }

}
