package com.example.employeemanagement.controllers;


import com.example.employeemanagement.entities.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
        Employee employee = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst().orElse(null);
        return new ResponseEntity<Employee>(employee, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Employee> createOne(@RequestBody Employee employee) {

        employee.setId(UUID.randomUUID());
        employee.setDepartmentId(UUID.randomUUID());

        employees.add(employee);

        return new ResponseEntity<Employee>(employee, HttpStatus.CREATED);
    }

    @PutMapping("/{employeeId}")
    public ResponseEntity<Employee> updateOne(@PathVariable UUID employeeId, @RequestBody Employee employee) {
        Employee res = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst().orElse(null);

        if (res == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        res.setFirstName(employee.getFirstName());
        res.setLastName(employee.getLastName());
        res.setEmail(employee.getEmail());
        res.setPhoneNumber(employee.getPhoneNumber());
        res.setHireDate(employee.getHireDate());
        res.setDepartmentId(employee.getDepartmentId());

        return new ResponseEntity<Employee>(res, HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{employeeId}")
    public ResponseEntity<Void> DeleteOne(@PathVariable UUID employeeId) {
        Employee res = employees.stream()
                .filter(emp -> emp.getId().equals(employeeId))
                .findFirst().orElse(null);

        if (res == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        employees.remove(res);

        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }
}
