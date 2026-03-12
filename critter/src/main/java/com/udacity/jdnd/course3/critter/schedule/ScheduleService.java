package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepo;
    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;
    private final CustomerRepository customerRepo;

    public ScheduleService(ScheduleRepository scheduleRepo,
                           EmployeeRepository employeeRepo,
                           PetRepository petRepo,
                           CustomerRepository customerRepo) {
        this.scheduleRepo = scheduleRepo;
        this.employeeRepo = employeeRepo;
        this.petRepo = petRepo;
        this.customerRepo = customerRepo;
    }

    public Schedule createSchedule(Schedule scheduleData, List<Long> empIds, List<Long> animalIds) {
        if (empIds != null && !empIds.isEmpty()) {
            List<Employee> assignedStaff = employeeRepo.findAllById(empIds);
            scheduleData.setEmployees(assignedStaff);
        }

        if (animalIds != null && !animalIds.isEmpty()) {
            List<Pet> assignedPets = petRepo.findAllById(animalIds);
            scheduleData.setPets(assignedPets);
        }

        return scheduleRepo.save(scheduleData);
    }

    public List<Schedule> getAllSchedules() {
        return scheduleRepo.findAll();
    }

    public List<Schedule> getScheduleForEmployee(Long staffId) {
        return employeeRepo.findById(staffId)
                .map(scheduleRepo::findAllByEmployees)
                .orElseThrow(() -> new RuntimeException("Staff member not found with ID: " + staffId));
    }

    public List<Schedule> getScheduleForPet(Long animalId) {
        Optional<Pet> targetPet = petRepo.findById(animalId);
        if (targetPet.isPresent()) {
            return scheduleRepo.findAllByPets(targetPet.get());
        }
        throw new RuntimeException("Target pet not found");
    }

    public List<Schedule> getScheduleForCustomer(Long ownerId) {
        Customer owner = customerRepo.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not located for ID: " + ownerId));

        List<Pet> ownedPets = owner.getPets();
        return scheduleRepo.findAllByPetsIn(ownedPets);
    }
}