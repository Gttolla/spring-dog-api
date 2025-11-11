package com.provateste.prova_teste.mappers;

import com.provateste.prova_teste.dtos.BreedRequest;
import com.provateste.prova_teste.dtos.BreedResponse;
import com.provateste.prova_teste.entities.Breed;

public class BreedMapper {
    
    public static Breed toEntity(BreedRequest request) {
        Breed b = new Breed();
        b.setName(request.name());
        return b;
    }

    public static BreedResponse toResponse(Breed breed) {
        return new BreedResponse(
            breed.getId(),
            breed.getName()
        );
    }
}
