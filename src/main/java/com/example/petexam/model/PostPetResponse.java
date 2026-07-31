package com.example.petexam.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostPetResponse implements Serializable {

    private String transactionId;
    private LocalDateTime dateCreated;
    private String name;
    private PetStatus status;

}
