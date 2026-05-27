package com.petstoremain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.petstoremain.entity.Pet;


public interface PetRepository extends JpaRepository<Pet, Integer> {

    List<Pet> findByType(String type);

}
