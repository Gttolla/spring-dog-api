package com.provateste.prova_teste.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.provateste.prova_teste.entities.Breed;

@Repository
public interface BreedRepository extends JpaRepository<Breed, Long> {

}