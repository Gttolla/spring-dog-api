package com.provateste.prova_teste.dtos;

import java.util.Set;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DogRequest(
    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters") 
    String name,
    
    @Min(value = 0, message = "Age must be non-negative")
    Integer age,

    String color,

    @NotNull(message = "Breed ID is required")
    Long breedId,

    Set<Long> ownerIds
) {}
