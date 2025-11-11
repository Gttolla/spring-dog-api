package com.provateste.prova_teste.mappers;

import java.util.stream.Collectors;

import com.provateste.prova_teste.dtos.DogRequest;
import com.provateste.prova_teste.dtos.DogResponse;
import com.provateste.prova_teste.entities.Dog;

public class DogMapper {
    
    public static Dog toEntity(DogRequest request) {
        Dog d = new Dog();
        d.setName(request.name());
        d.setAge(request.age());
        d.setColor(request.color());
        return d;
    }

    public static DogResponse toResponse(Dog dog) {
        return new DogResponse(
            dog.getId(),
            dog.getName(),
            dog.getAge(),
            dog.getColor(),
            dog.getBreed() == null ? null : BreedMapper.toResponse(dog.getBreed()),
            dog.getOwners().stream()
                .map(OwnerMapper::toResponse)
                .collect(Collectors.toSet())
        );
    }
}
