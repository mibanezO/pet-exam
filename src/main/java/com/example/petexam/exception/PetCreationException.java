package com.example.petexam.exception;

public class PetCreationException extends RuntimeException {
    public PetCreationException() {
        super("Could not create pet");
    }
}
