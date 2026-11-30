
package com.employee.employeemanagementsystem.controller;

import com.employee.employeemanagementsystem.entity.Employee;
import com.employee.employeemanagementsystem.entity.Payroll;
import com.employee.employeemanagementsystem.service.EmployeeService;
import com.employee.employeemanagementsystem.service.PayrollService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/payroll")
public class PayrollController {

    private final PayrollService payrollService;
    private final EmployeeService employeeService;

    public PayrollController(
            PayrollService payrollService,
            EmployeeService employeeService) {

        this.payrollService = payrollService;
        this.employeeService = employeeService;
    }

    // Payroll Dashboard
    @GetMapping
    public String viewPayroll(Model model) {

        model.addAttribute(
                "payrollList",
                payrollService.getAllPayroll());

        model.addAttribute(
                "totalPayroll",
                payrollService.countPayrollRecords());

        model.addAttribute(
                "paidCount",
                payrollService.countPaidPayroll());

        model.addAttribute(
                "pendingCount",
                payrollService.countPendingPayroll());

        return "payroll";
    }

    // Add Payroll Form
    @GetMapping("/new")
    public String addPayroll(Model model) {

        model.addAttribute("payroll", new Payroll());

        model.addAttribute(
                "employees",
                employeeService.getAllEmployees());

        model.addAttribute("today", LocalDate.now());

        return "payroll-form";
    }

    // Save Payroll
    @PostMapping("/save")
    public String savePayroll(
            @RequestParam Long employeeId,
            @RequestParam double basicSalary,
            @RequestParam double hra,
            @RequestParam double allowances,
            @RequestParam double deductions,
            @RequestParam String month,
            @RequestParam(required = false) LocalDate paymentDate) {

        Employee employee = employeeService
                .getEmployeeById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));

        if (payrollService.getPayrollByEmployee(employeeId)
                .stream()
                .anyMatch(p -> month.equals(p.getMonth()))) {

            throw new IllegalArgumentException(
                    "Payroll already exists for this employee and month");
        }

        Payroll payroll = new Payroll();

        payroll.setEmployee(employee);
        payroll.setBasicSalary(basicSalary);
        payroll.setHra(hra);
        payroll.setAllowances(allowances);
        payroll.setDeductions(deductions);
        payroll.setMonth(month);
        payroll.setPaymentDate(paymentDate);
        payroll.setPaymentStatus("PENDING");

        payrollService.savePayroll(payroll);

        return "redirect:/payroll";
    }

    // Mark Salary as Paid
    @GetMapping("/paid/{id}")
    public String markAsPaid(@PathVariable Long id) {

        payrollService.updatePaymentStatus(id, "PAID");

        return "redirect:/payroll";
    }

    // Mark Salary as Pending
    @GetMapping("/pending/{id}")
    public String markAsPending(@PathVariable Long id) {

        payrollService.updatePaymentStatus(id, "PENDING");

        return "redirect:/payroll";
    }

    // Delete Payroll
    @GetMapping("/delete/{id}")
    public String deletePayroll(@PathVariable Long id) {

        payrollService.deletePayroll(id);

        return "redirect:/payroll";
    }
}
