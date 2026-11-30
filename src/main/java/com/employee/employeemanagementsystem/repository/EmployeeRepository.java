package com.employee.employeemanagementsystem.repository;

import com.employee.employeemanagementsystem.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Page<Employee> findAll(Pageable pageable);

    Optional<Employee> findByEmail(String email);
}