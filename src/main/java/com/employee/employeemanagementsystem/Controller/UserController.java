
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.User;
import com.employee.employeemanagementsystem.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/new")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "user-form";
    }

    @PostMapping("/save")
    public String saveUser(
            @ModelAttribute User user,
            Model model) {

        try {
            userService.registerUser(user);
            return "redirect:/admin/users/new?success";

        } catch (IllegalArgumentException e) {
            model.addAttribute("user", user);
            model.addAttribute("error", e.getMessage());
            return "user-form";
        }
    }
}
