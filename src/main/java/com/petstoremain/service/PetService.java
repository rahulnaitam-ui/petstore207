package com.petstoremain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petstoremain.entity.Pet;
import com.petstoremain.repository.PetRepository;


@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    
    
    public Pet savePet(Pet pet) {
        return petRepository.save(pet);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }
}

