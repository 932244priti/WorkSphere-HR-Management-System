
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Attendance;
import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.service.AttendanceService;
import com.employee.employeemanagementsystem.service.EmployeeService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final EmployeeService employeeService;

    public AttendanceController(
            AttendanceService attendanceService,
            EmployeeService employeeService) {

        this.attendanceService = attendanceService;
        this.employeeService = employeeService;
    }

    // Attendance Dashboard
    @GetMapping
    public String viewAttendance(Model model) {

        model.addAttribute("attendanceList",
                attendanceService.getAllAttendance());

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        model.addAttribute("presentCount",
                attendanceService.countPresent());

        model.addAttribute("absentCount",
                attendanceService.countAbsent());

        model.addAttribute("halfDayCount",
                attendanceService.countHalfDay());

        model.addAttribute("today",
                LocalDate.now());

        return "attendance";
    }

    // Mark Attendance Form
    @GetMapping("/new")
    public String addAttendance(Model model) {

        model.addAttribute("attendance", new Attendance());

        model.addAttribute("employees",
                employeeService.getAllEmployees());

        model.addAttribute("today", LocalDate.now());

        return "attendance-form";
    }

    // Save Attendance
    @PostMapping("/save")
    public String saveAttendance(
            @RequestParam Long employeeId,
            @RequestParam LocalDate attendanceDate,
            @RequestParam(required = false) LocalTime checkIn,
            @RequestParam(required = false) LocalTime checkOut,
            @RequestParam String status) {

        Employee employee = employeeService
                .getEmployeeById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        Attendance attendance = attendanceService
                .getEmployeeAttendanceByDate(employeeId, attendanceDate)
                .orElse(new Attendance());

        attendance.setEmployee(employee);
        attendance.setAttendanceDate(attendanceDate);
        attendance.setCheckIn(checkIn);
        attendance.setCheckOut(checkOut);
        attendance.setStatus(status);

        attendanceService.saveAttendance(attendance);

        return "redirect:/attendance";
    }

    // Delete Attendance
    @GetMapping("/delete/{id}")
    public String deleteAttendance(@PathVariable Long id) {

        attendanceService.deleteAttendance(id);

        return "redirect:/attendance";
    }
}
