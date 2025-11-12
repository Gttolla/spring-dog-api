package com.dogapi.dogapi.dtos;

import java.util.Set;

public record DogResponse(
    Long id,
    String name,
    Integer age,
    String color,
    BreedResponse breed,
    Set<OwnerResponse> owners
) {}