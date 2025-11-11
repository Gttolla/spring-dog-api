package com.provateste.prova_teste.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.provateste.prova_teste.dtos.OwnerResponse;
import com.provateste.prova_teste.mappers.OwnerMapper;
import com.provateste.prova_teste.repositories.OwnerRepository;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepository repository;

    public List<OwnerResponse> getOwners() {
        return repository.findAll()
                .stream()
                .map(OwnerMapper::toResponse)
                .toList();
    }
}
