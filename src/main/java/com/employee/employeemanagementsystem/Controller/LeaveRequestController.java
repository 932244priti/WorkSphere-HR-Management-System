
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.entity.LeaveRequest;
import com.employee.employeemanagementsystem.service.EmployeeService;
import com.employee.employeemanagementsystem.service.LeaveRequestService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/leaves")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;
    private final EmployeeService employeeService;

    public LeaveRequestController(
            LeaveRequestService leaveRequestService,
            EmployeeService employeeService) {

        this.leaveRequestService = leaveRequestService;
        this.employeeService = employeeService;
    }

    // Leave Dashboard
    @GetMapping
    public String viewLeaves(Model model) {

        model.addAttribute("leaveRequests",
                leaveRequestService.getAllLeaveRequests());

        model.addAttribute("pendingCount",
                leaveRequestService.countPendingLeaves());

        model.addAttribute("approvedCount",
                leaveRequestService.countApprovedLeaves());

        model.addAttribute("rejectedCount",
                leaveRequestService.countRejectedLeaves());

        return "leaves";
    }

    // Apply Leave Form
    @GetMapping("/new")
    public String applyLeave(Model model) {

        model.addAttribute("leaveRequest", new LeaveRequest());

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        model.addAttribute("today", LocalDate.now());

        return "leave-form";
    }

    // Save Leave Request
    @PostMapping("/save")
    public String saveLeave(
            @RequestParam Long employeeId,
            @RequestParam String leaveType,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate,
            @RequestParam String reason) {

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException(
                    "End date cannot be before start date");
        }

        Employee employee = employeeService
                .getEmployeeById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        LeaveRequest leaveRequest = new LeaveRequest();

        leaveRequest.setEmployee(employee);
        leaveRequest.setLeaveType(leaveType);
        leaveRequest.setStartDate(startDate);
        leaveRequest.setEndDate(endDate);
        leaveRequest.setReason(reason);
        leaveRequest.setStatus("PENDING");
        leaveRequest.setAppliedDate(LocalDate.now());

        leaveRequestService.saveLeaveRequest(leaveRequest);

        return "redirect:/leaves";
    }

    // Approve Leave
    @GetMapping("/approve/{id}")
    public String approveLeave(@PathVariable Long id) {

        leaveRequestService.updateLeaveStatus(id, "APPROVED");

        return "redirect:/leaves";
    }

    // Reject Leave
    @GetMapping("/reject/{id}")
    public String rejectLeave(@PathVariable Long id) {

        leaveRequestService.updateLeaveStatus(id, "REJECTED");

        return "redirect:/leaves";
    }

    // Delete Leave
    @GetMapping("/delete/{id}")
    public String deleteLeave(@PathVariable Long id) {

        leaveRequestService.deleteLeave(id);

        return "redirect:/leaves";
    }
}
