package com.provateste.prova_teste.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.provateste.prova_teste.dtos.OwnerResponse;
import com.provateste.prova_teste.services.OwnerService;

@RestController
@RequestMapping("owners")
@CrossOrigin
public class OwnerController {

    @Autowired
    private OwnerService service;

    @GetMapping
    public ResponseEntity<List<OwnerResponse>> getDogs() {
        return ResponseEntity.ok(service.getOwners());
    }
}
