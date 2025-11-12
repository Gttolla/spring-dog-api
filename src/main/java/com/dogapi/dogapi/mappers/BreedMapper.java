package com.dogapi.dogapi.mappers;

import com.dogapi.dogapi.dtos.BreedRequest;
import com.dogapi.dogapi.dtos.BreedResponse;
import com.dogapi.dogapi.entities.Breed;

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
