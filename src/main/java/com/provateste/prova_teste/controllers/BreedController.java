package com.provateste.prova_teste.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.provateste.prova_teste.dtos.BreedResponse;
import com.provateste.prova_teste.services.BreedService;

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
