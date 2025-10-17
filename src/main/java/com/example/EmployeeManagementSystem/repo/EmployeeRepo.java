package com.example.EmployeeManagementSystem.repo;

import com.example.EmployeeManagementSystem.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

        List<Employee> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);
    }


