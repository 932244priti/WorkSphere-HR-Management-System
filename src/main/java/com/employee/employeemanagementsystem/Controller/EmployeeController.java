
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.service.EmployeeService;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Dashboard Statistics
    private void addDashboardCounts(Model model) {
        model.addAttribute("totalEmployees",
                employeeService.countEmployees());

        model.addAttribute("itEmployees",
                employeeService.countITEmployees());

        model.addAttribute("hrEmployees",
                employeeService.countHREmployees());

        model.addAttribute("financeEmployees",
                employeeService.countFinanceEmployees());
    }

    // Dashboard Page
    @GetMapping("/")
    public String dashboard(Model model) {
        addDashboardCounts(model);

        Page<Employee> employeePage =
                employeeService.getEmployeesPage(0, 5);

        model.addAttribute("recentEmployees",
                employeePage.getContent());

        return "dashboard";
    }

    // Employee List Page - Search + Filter + Pagination
    @GetMapping("/employees")
    public String viewEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String department,
            Model model) {

        int pageSize = 5;
        page = Math.max(page, 0);

        Page<Employee> employeePage =
                employeeService.searchAndFilterEmployees(
                        keyword, department, page, pageSize);

        // Handle invalid page number
        if (employeePage.getTotalPages() > 0 &&
                page >= employeePage.getTotalPages()) {

            page = employeePage.getTotalPages() - 1;

            employeePage =
                    employeeService.searchAndFilterEmployees(
                            keyword, department, page, pageSize);
        }

        model.addAttribute("employees",
                employeePage.getContent());

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages",
                employeePage.getTotalPages());

        model.addAttribute("keyword", keyword);
        model.addAttribute("department", department);

        addDashboardCounts(model);

        return "employees";
    }

    // Add Employee Page
    @GetMapping("/employees/new")
    public String addEmployee(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    // Save Employee
    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Edit Employee Page
    @GetMapping("/employees/edit/{id}")
    public String editEmployee(
            @PathVariable Long id,
            Model model) {

        Employee employee = employeeService.getEmployeeById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        model.addAttribute("employee", employee);
        return "employee-form";
    }

    // View Employee Details
    @GetMapping("/employees/view/{id}")
    public String viewEmployee(
            @PathVariable Long id,
            Model model) {

        Employee employee = employeeService.getEmployeeById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        model.addAttribute("employee", employee);
        return "employee-details";
    }

    // Delete Employee
    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}
