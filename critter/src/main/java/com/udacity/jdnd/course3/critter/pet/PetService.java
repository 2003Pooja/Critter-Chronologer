package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepo;
    private final CustomerRepository customerRepo;

    public PetService(PetRepository petRepo, CustomerRepository customerRepo) {
        this.petRepo = petRepo;
        this.customerRepo = customerRepo;
    }

    public Pet savePet(Pet petEntity, Long ownerId) {
        Customer petOwner = customerRepo.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + ownerId));

        petEntity.setCustomer(petOwner);
        Pet persistedPet = petRepo.save(petEntity);

        List<Pet> ownerPets = petOwner.getPets();
        if (ownerPets == null) {
            ownerPets = new ArrayList<>();
        }
        ownerPets.add(persistedPet);
        petOwner.setPets(ownerPets);

        customerRepo.save(petOwner);

        return persistedPet;
    }

    public Pet getPet(Long id) {
        return petRepo.findById(id).orElseThrow(() -> new RuntimeException("Pet not found"));
    }

    public List<Pet> getAllPets() {
        return petRepo.findAll();
    }

    public List<Pet> getPetsByOwner(Long ownerId) {
        return petRepo.findAllByCustomerId(ownerId);
    }
}