package com.example.EmployeeManagementSystem.dto;

import lombok.Data;

@Data
public class EmployeeRequest {
    private String name;
    private String email;
    private String phoneNumber;
    private String password;
    private int age;
}
