package com.dogapi.dogapi.services;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dogapi.dogapi.dtos.DogRequest;
import com.dogapi.dogapi.dtos.DogResponse;
import com.dogapi.dogapi.entities.Breed;
import com.dogapi.dogapi.entities.Dog;
import com.dogapi.dogapi.entities.Owner;
import com.dogapi.dogapi.mappers.DogMapper;
import com.dogapi.dogapi.repositories.BreedRepository;
import com.dogapi.dogapi.repositories.DogRepository;
import com.dogapi.dogapi.repositories.OwnerRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class DogService {

    @Autowired
    private DogRepository repository;

    @Autowired
    private BreedRepository breedRepository;

    @Autowired
    private OwnerRepository ownerRepository;

    public List<DogResponse> getDogs() {
        return repository.findAll()
                .stream()
                .map(DogMapper::toResponse)
                .toList();
    }

    public DogResponse getDogById(long id) {
        return repository.findById(id)
                .map(DogMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Dog not found with id: " + id));
    }

    public void deleteDogById(long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
        } else {
            throw new EntityNotFoundException("Dog not found with id: " + id);
        }
    }

    public DogResponse saveDog(DogRequest request) {
        Dog dog = DogMapper.toEntity(request);

        Breed breed = breedRepository.findById(request.breedId())
                .orElseThrow(() -> new EntityNotFoundException("Breed not found with id: " + request.breedId()));
        dog.setBreed(breed);

        if (request.ownerIds() != null && !request.ownerIds().isEmpty()) {
            Set<Owner> owners = new HashSet<>();
            for (Long ownerId : request.ownerIds()) {
                Owner owner = ownerRepository.findById(ownerId)
                        .orElseThrow(() -> new EntityNotFoundException("Owner not found with id: " + ownerId));

                owners.add(owner);
            }
            dog.setOwners(owners);
        }

        Dog savedDog = repository.save(dog);
        return DogMapper.toResponse(savedDog);
    }

    public void updateDogById(DogRequest request, long id) {
        Dog dog = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Dog not found with id: " + id));

        dog.setName(request.name());
        dog.setColor(request.color());
        dog.setAge(request.age());

        Breed breed = breedRepository.findById(request.breedId())
                .orElseThrow(() -> new EntityNotFoundException("Breed not found with id: " + request.breedId()));
        dog.setBreed(breed);

        if (request.ownerIds() != null && !request.ownerIds().isEmpty()) {
            Set<Owner> owners = new HashSet<>();
            for (Long ownerId : request.ownerIds()) {
                Owner owner = ownerRepository.findById(ownerId)
                        .orElseThrow(() -> new EntityNotFoundException("Owner not found with id: " + ownerId));

                owners.add(owner);
            }
            dog.setOwners(owners);
        } else {
            dog.getOwners().clear();
        }

        repository.save(dog);
    }

    public List<DogResponse> getDogsByBreedId(long breedId) {
        return repository.findByBreedId(breedId).stream()
                .map(DogMapper::toResponse)
                .toList();
    }

    public List<DogResponse> getDogsByOwnerId(long ownerId) {
        return repository.findByOwnersId(ownerId).stream()
            .map(DogMapper::toResponse)
            .toList();
    }
}
