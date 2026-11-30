
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Department;
import com.employee.employeemanagementsystem.service.DepartmentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    // Department List
    @GetMapping
    public String viewDepartments(Model model) {

        model.addAttribute("departments",
                departmentService.getAllDepartments());

        model.addAttribute("totalDepartments",
                departmentService.countDepartments());

        return "departments";
    }

    // Add Department Form
    @GetMapping("/new")
    public String addDepartment(Model model) {

        model.addAttribute("department", new Department());

        return "department-form";
    }

    // Save Department
    @PostMapping("/save")
    public String saveDepartment(
            @ModelAttribute Department department) {

        departmentService.saveDepartment(department);

        return "redirect:/departments";
    }

    // Edit Department
    @GetMapping("/edit/{id}")
    public String editDepartment(
            @PathVariable Long id,
            Model model) {

        Department department =
                departmentService.getDepartmentById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Department Not Found"));

        model.addAttribute("department", department);

        return "department-form";
    }

    // Delete Department
    @GetMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return "redirect:/departments";
    }
}
