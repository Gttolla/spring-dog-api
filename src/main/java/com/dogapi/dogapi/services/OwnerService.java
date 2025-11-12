package com.dogapi.dogapi.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dogapi.dogapi.dtos.OwnerResponse;
import com.dogapi.dogapi.mappers.OwnerMapper;
import com.dogapi.dogapi.repositories.OwnerRepository;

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
