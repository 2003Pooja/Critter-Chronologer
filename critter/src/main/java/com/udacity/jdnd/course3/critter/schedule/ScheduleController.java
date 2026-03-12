package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.user.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleRequest) {
        Schedule scheduleEntity = new Schedule();

        scheduleEntity.setDate(scheduleRequest.getDate());
        scheduleEntity.setActivities(scheduleRequest.getActivities());

        Schedule result = scheduleService.createSchedule(
                scheduleEntity,
                scheduleRequest.getEmployeeIds(),
                scheduleRequest.getPetIds()
        );

        return mapToScheduleDTO(result);
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        return scheduleService.getAllSchedules()
                .stream()
                .map(this::mapToScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {
        List<Schedule> petSchedules = scheduleService.getScheduleForPet(petId);
        return petSchedules.stream()
                .map(this::mapToScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
        return scheduleService.getScheduleForEmployee(employeeId)
                .stream()
                .map(this::mapToScheduleDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        List<Schedule> customerSchedules = scheduleService.getScheduleForCustomer(customerId);
        return customerSchedules.stream()
                .map(this::mapToScheduleDTO)
                .collect(Collectors.toList());
    }

    private ScheduleDTO mapToScheduleDTO(Schedule schedule) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setDate(schedule.getDate());
        dto.setActivities(schedule.getActivities());

        // Check if employees exist before trying to map them
        if (schedule.getEmployees() != null) {
            dto.setEmployeeIds(schedule.getEmployees().stream()
                    .map(Employee::getId)
                    .collect(Collectors.toList()));
        }

        // Check if pets exist before trying to map them
        if (schedule.getPets() != null) {
            dto.setPetIds(schedule.getPets().stream()
                    .map(Pet::getId)
                    .collect(Collectors.toList()));
        }
        return dto;
    }
}