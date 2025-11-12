package com.dogapi.dogapi.mappers;

import java.util.stream.Collectors;

import com.dogapi.dogapi.dtos.DogRequest;
import com.dogapi.dogapi.dtos.DogResponse;
import com.dogapi.dogapi.entities.Dog;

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
