
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.repository.EmployeeRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyPortalController {

    private final EmployeeRepository employeeRepository;

    public MyPortalController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/my/dashboard")
    public String employeeDashboard(Authentication authentication,
                                    Model model) {

        model.addAttribute("username", authentication.getName());

        return "employee-dashboard";
    }

    @GetMapping("/my/profile")
    public String myProfile(Authentication authentication, Model model) {

        Employee employee = employeeRepository
                .findByEmail(authentication.getName())
                .orElse(null);

        model.addAttribute("employee", employee);

        return "my-profile";
    }
}
