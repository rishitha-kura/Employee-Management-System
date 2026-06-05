package com.ganesh.employee_management_system.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import com.ganesh.employee_management_system.entity.Employee;
import org.springframework.web.bind.annotation.PathVariable;
import com.ganesh.employee_management_system.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @Autowired
    private EmployeeService employeeService;

   @GetMapping("/")
public String home(Model model) {

    model.addAttribute("employees",
            employeeService.getAllEmployees());

    return "index";
}
@PostMapping("/saveEmployee")
public String saveEmployee(
        @RequestParam String name,
        @RequestParam String email) {

    Employee employee = new Employee();
    employee.setName(name);
    employee.setEmail(email);

    employeeService.saveEmployee(employee);

    return "redirect:/";
}
@GetMapping("/editEmployee/{id}")
public String editEmployee(@PathVariable Long id, Model model) {

    Employee employee = employeeService.getEmployeeById(id);

    model.addAttribute("employee", employee);

    return "edit_employee";
}

@PostMapping("/updateEmployee")
public String updateEmployee(Employee employee) {

    employeeService.saveEmployee(employee);

    return "redirect:/";
}

@GetMapping("/deleteEmployee/{id}")
public String deleteEmployee(@PathVariable Long id) {

    employeeService.deleteEmployee(id);

    return "redirect:/";
}
}