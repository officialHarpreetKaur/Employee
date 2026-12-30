package com.harpreet.employee_mgmt_service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private List<Employee> employees = new ArrayList<>();

    @PostMapping("/employee")
    public void addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        for(Employee employee : employees){
            if(employee.getId() == id){
                return employee;
            }
        }
        return null; // or throw an exception if preferred
    }

    @PutMapping("/employee/{id}")
    public void updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmployee) {
        // for (int i = 0; i < employees.size(); i++) {
        //     if (employees.get(i).getId() == id) {
        //         employees.set(i, updatedEmployee);
        //         return;
        //     }
        // }

        for(Employee employee : employees){
            if(employee.getId() == id){
                employee.setName(updatedEmployee.getName());
                employee.setDepartment(updatedEmployee.getDepartment());
                employee.setSalary(updatedEmployee.getSalary());
                return;
            }
        }
    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable int id) {
        employees.removeIf(employee -> employee.getId() == id);
    }

    @GetMapping("/employees/department/{department}")
    public List<Employee> getEmployeesByDepartment(@PathVariable String department) {
        // List<Employee> departmentEmployees = new ArrayList<>();
        // for (Employee employee : employees) {
        //     if (employee.getDepartment().equalsIgnoreCase(department)) {
        //         departmentEmployees.add(employee);
        //     }
        // }
        // return departmentEmployees;

        return employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase(department))
                .toList();

    }

    @PutMapping("/employee/salary/{id}")
    public void increaseSalaryByPercentage(@PathVariable int id, @RequestParam double percentage) {
        for(Employee employee : employees){
            if(employee.getId() == id){
                double newSalary = employee.getSalary() * (1 + percentage / 100);
                employee.setSalary(newSalary);
                return;
            }
        }
    }

}
