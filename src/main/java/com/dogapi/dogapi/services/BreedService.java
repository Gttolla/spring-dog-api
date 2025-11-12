package com.dogapi.dogapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dogapi.dogapi.dtos.BreedResponse;
import com.dogapi.dogapi.mappers.BreedMapper;
import com.dogapi.dogapi.repositories.BreedRepository;

@Service
public class BreedService {

    @Autowired
    private BreedRepository repository;

    public List<BreedResponse> getBreeds() {
        return repository.findAll()
                .stream()
                .map(BreedMapper::toResponse)
                .toList();
    }
}
