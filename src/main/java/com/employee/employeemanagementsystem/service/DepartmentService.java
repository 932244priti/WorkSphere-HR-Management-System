
package com.employee.employeemanagementsystem.service;

import com.employee.employeemanagementsystem.entity.Department;
import com.employee.employeemanagementsystem.repository.DepartmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    // Add or Update Department
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Get Department By ID
    public Optional<Department> getDepartmentById(Long id) {
        return departmentRepository.findById(id);
    }

    // Delete Department
    public void deleteDepartment(Long id) {
        departmentRepository.deleteById(id);
    }

    // Count Departments
    public long countDepartments() {
        return departmentRepository.count();
    }

    // Check Department Name
    public boolean existsByName(String name) {
        return departmentRepository.existsByName(name);
    }
}
