package com.provateste.prova_teste.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.provateste.prova_teste.entities.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {

}