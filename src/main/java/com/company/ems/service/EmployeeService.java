package com.company.ems.service;

import com.company.ems.entity.Employee;
import java.util.List;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employeeDetails);

    void deleteEmployee(Long id);

    List<Employee> findByDepartment(String department);

    List<Employee> findBySalaryGreaterThan(Double salary);
}
