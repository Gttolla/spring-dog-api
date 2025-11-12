package com.dogapi.dogapi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dogapi.dogapi.entities.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {

}