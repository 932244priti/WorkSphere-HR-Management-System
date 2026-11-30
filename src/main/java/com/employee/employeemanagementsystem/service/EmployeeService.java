
package com.employee.employeemanagementsystem.service;
import org.springframework.data.domain.PageImpl;
import java.util.List;
import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.repository.EmployeeRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Add Employee
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get All Employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get Employee By ID
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    // Update Employee
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setMobileNumber(employee.getMobileNumber());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setAddress(employee.getAddress());
        existingEmployee.setJoiningDate(employee.getJoiningDate());

        return employeeRepository.save(existingEmployee);
    }

    // Delete Employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Count Employees
    public long countEmployees() {
        return employeeRepository.count();
    }

    // Search Employees
    public List<Employee> searchEmployees(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return employeeRepository.findAll();
        }

        String search = keyword.trim().toLowerCase();

        return employeeRepository.findAll().stream()
                .filter(employee ->
                        (employee.getName() != null &&
                                employee.getName().toLowerCase().contains(search))
                                ||
                                (employee.getEmail() != null &&
                                        employee.getEmail().toLowerCase().contains(search))
                                ||
                                (employee.getDepartment() != null &&
                                        employee.getDepartment().toLowerCase().contains(search))
                )
                .toList();
    }

    // Filter Employees By Department
    public List<Employee> getEmployeesByDepartment(String department) {

        if (department == null || department.trim().isEmpty()) {
            return employeeRepository.findAll();
        }

        return employeeRepository.findAll().stream()
                .filter(employee ->
                        employee.getDepartment() != null &&
                                employee.getDepartment().equalsIgnoreCase(department.trim())
                )
                .toList();
    }

    // Count IT Employees
    public long countITEmployees() {
        return employeeRepository.findAll().stream()
                .filter(e -> "IT".equalsIgnoreCase(e.getDepartment()))
                .count();
    }

    // Count HR Employees
    public long countHREmployees() {
        return employeeRepository.findAll().stream()
                .filter(e -> "HR".equalsIgnoreCase(e.getDepartment()))
                .count();
    }

    // Count Finance Employees
    public long countFinanceEmployees() {
        return employeeRepository.findAll().stream()
                .filter(e -> "Finance".equalsIgnoreCase(e.getDepartment()))
                .count();
    }

    // Get Employees With Pagination
    public Page<Employee> getEmployeesPage(int page, int size) {

        return employeeRepository.findAll(
                PageRequest.of(page, size)
        );
    }
    // Search and Filter Employees
    public Page<Employee> searchAndFilterEmployees(
            String keyword, String department, int page, int size) {

        List<Employee> filteredEmployees = employeeRepository.findAll()
                .stream()

                .filter(employee ->
                        keyword == null || keyword.isBlank()
                                || (employee.getName() != null &&
                                employee.getName().toLowerCase().contains(keyword.toLowerCase()))
                                || (employee.getEmail() != null &&
                                employee.getEmail().toLowerCase().contains(keyword.toLowerCase()))
                                || (employee.getDepartment() != null &&
                                employee.getDepartment().toLowerCase().contains(keyword.toLowerCase()))
                )

                .filter(employee ->
                        department == null || department.isBlank()
                                || (employee.getDepartment() != null &&
                                employee.getDepartment().equalsIgnoreCase(department))
                )

                .toList();

        int start = Math.min(page * size, filteredEmployees.size());
        int end = Math.min(start + size, filteredEmployees.size());

        return new PageImpl<>(
                filteredEmployees.subList(start, end),
                org.springframework.data.domain.PageRequest.of(page, size),
                filteredEmployees.size()
        );
    }
}
