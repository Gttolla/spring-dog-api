package com.dogapi.dogapi.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dogapi.dogapi.dtos.BreedResponse;
import com.dogapi.dogapi.services.BreedService;

@RestController
@RequestMapping("breeds")
@CrossOrigin
public class BreedController {

    @Autowired
    private BreedService service;

    @GetMapping
    public ResponseEntity<List<BreedResponse>> getBreeds() {
        return ResponseEntity.ok(service.getBreeds());
    }
}
