package com.company.ems.dto;

import com.company.ems.entity.Employee;

public class EmployeeSummaryDto {

    private Long id;
    private String name;
    private String department;

    // Constructors
    public EmployeeSummaryDto() {
    }

    public EmployeeSummaryDto(Long id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public EmployeeSummaryDto(Employee employee) {
        this.id = employee.getId();
        this.name = employee.getName();
        this.department = employee.getDepartment();
    }

    // Getters and Setters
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
