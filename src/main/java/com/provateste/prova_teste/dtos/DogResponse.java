package com.provateste.prova_teste.dtos;

import java.util.Set;

public record DogResponse(
    Long id,
    String name,
    Integer age,
    String color,
    BreedResponse breed,
    Set<OwnerResponse> owners
) {}