package com.example.employeemanagement.entities;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class Employee {
    private UUID id;

    @NotNull(message = "first name is required.")
    @Size(min = 3, max = 50, message = "length should be between 3, 50 chars.")
    private String firstName;

    @NotNull(message = "last name is required.")
    @Size(min = 3, max = 50, message = "length should be between 3, 50 chars.")
    private String lastName;

    @NotNull(message = "Email is required.")
    @Email(message = "Invalid email format.")
    private String email;

    @NotNull(message = "Phone is required.")
//    @Pattern(regexp = "^(?:\\+20|0)?1(?:0|1|2|5)\\d{8}$", message = "Invalid phone number format.")
    private String phoneNumber;

    @PastOrPresent(message = "Hire date must be today or in the past.")
    private LocalDate hireDate;

    private String position;
    private UUID departmentId;
}
