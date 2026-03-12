package com.udacity.jdnd.course3.critter.pet;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petRequest) {
        Pet petEntity = mapDtoToPet(petRequest);
        Pet result = petService.savePet(petEntity, petRequest.getOwnerId());
        return mapPetToDto(result);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {
        Pet foundPet = petService.getPet(petId);
        return mapPetToDto(foundPet);
    }

    @GetMapping
    public List<PetDTO> getPets() {
        List<Pet> allPets = petService.getAllPets();
        return allPets.stream()
                .map(this::mapPetToDto)
                .toList();
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {
        List<Pet> ownerPets = petService.getPetsByOwner(ownerId);
        List<PetDTO> responseList = new ArrayList<>();

        for (Pet pet : ownerPets) {
            responseList.add(mapPetToDto(pet));
        }
        return responseList;
    }

    private PetDTO mapPetToDto(Pet pet) {
        PetDTO petDTO = new PetDTO();
        petDTO.setId(pet.getId());
        petDTO.setName(pet.getName());
        petDTO.setType(pet.getType());
        petDTO.setBirthDate(pet.getBirthDate());
        petDTO.setNotes(pet.getNotes());

        if (pet.getCustomer() != null) {
            petDTO.setOwnerId(pet.getCustomer().getId());
        }
        return petDTO;
    }

    private Pet mapDtoToPet(PetDTO petDTO) {
        Pet pet = new Pet();
        pet.setName(petDTO.getName());
        pet.setType(petDTO.getType());
        pet.setBirthDate(petDTO.getBirthDate());
        pet.setNotes(petDTO.getNotes());
        return pet;
    }
}