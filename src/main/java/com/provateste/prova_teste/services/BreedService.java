package com.provateste.prova_teste.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.provateste.prova_teste.dtos.BreedResponse;
import com.provateste.prova_teste.mappers.BreedMapper;
import com.provateste.prova_teste.repositories.BreedRepository;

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
