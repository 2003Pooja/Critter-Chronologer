package com.udacity.jdnd.course3.critter.user;

import jakarta.persistence.*;
import java.time.DayOfWeek;
import java.util.Set;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_name", nullable = false, length = 128)
    private String name;

    @ElementCollection(targetClass = EmployeeSkill.class)
    @CollectionTable(
            name = "employee_specializations", // Unique table name
            joinColumns = @JoinColumn(name = "emp_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "skill_name")
    private Set<EmployeeSkill> skills;

    @ElementCollection(targetClass = DayOfWeek.class)
    @CollectionTable(
            name = "employee_availability", // Unique table name
            joinColumns = @JoinColumn(name = "emp_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "work_day")
    private Set<DayOfWeek> daysAvailable;


    public Employee() {}

    public Employee(String name, Set<EmployeeSkill> skills) {
        this.name = name;
        this.skills = skills;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }

    public Set<DayOfWeek> getDaysAvailable() {
        return daysAvailable;
    }

    public void setDaysAvailable(Set<DayOfWeek> daysAvailable) {
        this.daysAvailable = daysAvailable;
    }
}