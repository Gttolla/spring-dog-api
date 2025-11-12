package com.dogapi.dogapi.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dogapi.dogapi.entities.Dog;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
    List<Dog> findByBreedId(long breedId);
    List<Dog> findByOwnersId(long ownerId);
}