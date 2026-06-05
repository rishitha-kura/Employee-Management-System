package com.ganesh.employee_management_system.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ganesh.employee_management_system.entity.Employee;
import com.ganesh.employee_management_system.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    public Employee updateEmployee(Long id, Employee employee) {

    Employee existingEmployee =
            employeeRepository.findById(id).orElse(null);

    existingEmployee.setName(employee.getName());
    existingEmployee.setEmail(employee.getEmail());

    return employeeRepository.save(existingEmployee);
}


public Employee getEmployeeById(Long id) {
    return employeeRepository.findById(id).orElse(null);
}

public void deleteEmployee(Long id) {
    employeeRepository.deleteById(id);
}
}