package com.provateste.prova_teste.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.provateste.prova_teste.dtos.DogRequest;
import com.provateste.prova_teste.dtos.DogResponse;
import com.provateste.prova_teste.services.DogService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("dogs")
@CrossOrigin
public class DogController {

    @Autowired
    private DogService service;

    @GetMapping
    public ResponseEntity<List<DogResponse>> getDogs() {
        return ResponseEntity.ok(service.getDogs());
    }

    @GetMapping("{id}")
    public ResponseEntity<DogResponse> getDogById(@PathVariable long id) {
        return ResponseEntity.ok(service.getDogById(id));
    }

    @GetMapping("breed/{breedId}")
    public ResponseEntity<List<DogResponse>> getDogsByBreedId(@PathVariable long breedId) {
        return ResponseEntity.ok(service.getDogsByBreedId(breedId));
    }

    @GetMapping("owner/{ownerId}")
    public ResponseEntity<List<DogResponse>> getDogsByOwnerId(@PathVariable long ownerId) {
        return ResponseEntity.ok(service.getDogsByOwnerId(ownerId));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteDogById(@PathVariable long id) {
        service.deleteDogById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<DogResponse> postDog(@Valid @RequestBody DogRequest request) {
        DogResponse response = service.saveDog(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("{id}")
    public ResponseEntity<Void> putDogById(@PathVariable long id, @Valid @RequestBody DogRequest request) {
        service.updateDogById(request, id);
        return ResponseEntity.noContent().build();
    }
}
