package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.pet.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final CustomerRepository customerRepo;
    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;

    public UserService(CustomerRepository customerRepo,
                       EmployeeRepository employeeRepo,
                       PetRepository petRepo) {
        this.customerRepo = customerRepo;
        this.employeeRepo = employeeRepo;
        this.petRepo = petRepo;
    }

    public Customer saveCustomer(Customer customerEntity) {
        return customerRepo.save(customerEntity);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));
    }

    public Employee saveEmployee(Employee employeeEntity) {
        return employeeRepo.save(employeeEntity);
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
    }

    public void setAvailability(Set<DayOfWeek> days, Long empId) {
        employeeRepo.findById(empId).ifPresent(worker -> {
            worker.setDaysAvailable(days);
            employeeRepo.save(worker);
        });
    }

    public List<Employee> findEmployeesForService(DayOfWeek dayOfWeek, Set<EmployeeSkill> requiredSkills) {
        // Calling the custom query method we defined in the refactored EmployeeRepository
        List<Employee> availableOnDay = employeeRepo.findEmployeesByAvailability(dayOfWeek);

        return availableOnDay.stream()
                .filter(emp -> emp.getSkills().containsAll(requiredSkills))
                .collect(Collectors.toList());
    }

    public Customer getOwnerByPet(Long petId) {
        return customerRepo.findByPetId(petId)
                .orElseThrow(() -> new RuntimeException("No owner found for pet ID: " + petId));
    }
}