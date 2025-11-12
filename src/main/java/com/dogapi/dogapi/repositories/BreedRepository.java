package com.dogapi.dogapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dogapi.dogapi.entities.Breed;

@Repository
public interface BreedRepository extends JpaRepository<Breed, Long> {

}