package com.example.employeemanagement.controllers;


import com.example.employeemanagement.entities.Employee;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    ArrayList<Employee> employees = new ArrayList<>();

    @GetMapping
    public ResponseEntity<ArrayList<Employee>> getAll() {
        return new ResponseEntity<ArrayList<Employee>>(employees, HttpStatus.OK);
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<Employee> getOne(@PathVariable UUID employeeId) {
        Optional<Employee> employee = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst();

        if (employee.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Employee>(employee.get(), HttpStatus.OK);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> DeleteOne(@PathVariable UUID employeeId) {
        Optional<Employee> res = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst();

        if (res.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        employees.remove(res.get());

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<Employee> updateOne(@PathVariable UUID employeeId, @RequestBody @Valid Employee employee) {
        Optional<Employee> existingEmployee = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst();

        if (existingEmployee.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Employee updatedEmployee = existingEmployee.get();

        updatedEmployee.setFirstName(employee.getFirstName());
        updatedEmployee.setLastName(employee.getLastName());
        updatedEmployee.setEmail(employee.getEmail());
        updatedEmployee.setPhoneNumber(employee.getPhoneNumber());
        updatedEmployee.setHireDate(employee.getHireDate());
        updatedEmployee.setDepartmentId(employee.getDepartmentId());

        return new ResponseEntity<Employee>(updatedEmployee, HttpStatus.NO_CONTENT);
    }

    @PostMapping
    public ResponseEntity<Employee> createOne(@RequestBody @Valid Employee employee) {

        employee.setId(UUID.randomUUID());
        employee.setDepartmentId(UUID.randomUUID());

        employees.add(employee);

        return new ResponseEntity<Employee>(employee, HttpStatus.CREATED);
    }

}
