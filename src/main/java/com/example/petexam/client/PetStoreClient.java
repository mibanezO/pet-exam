package com.example.petexam.client;

import retrofit2.http.*;

import java.util.concurrent.CompletableFuture;

public interface PetStoreClient {

    @GET("pet/{petId}")
    CompletableFuture<PetDTO> getPetById(@Path("petId") Long petId);

    @POST("pet")
    CompletableFuture<PetDTO> postPet(@Body PetDTO petDTO);

}
