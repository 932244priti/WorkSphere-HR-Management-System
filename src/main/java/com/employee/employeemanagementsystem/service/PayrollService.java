
package com.employee.employeemanagementsystem.service;

import com.employee.employeemanagementsystem.entity.Payroll;
import com.employee.employeemanagementsystem.repository.PayrollRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PayrollService {

    private final PayrollRepository payrollRepository;

    public PayrollService(PayrollRepository payrollRepository) {
        this.payrollRepository = payrollRepository;
    }

    // Calculate Net Salary
    public double calculateNetSalary(
            double basicSalary,
            double hra,
            double allowances,
            double deductions) {

        return basicSalary + hra + allowances - deductions;
    }

    // Save Payroll
    public Payroll savePayroll(Payroll payroll) {

        if (payroll.getBasicSalary() < 0 ||
                payroll.getHra() < 0 ||
                payroll.getAllowances() < 0 ||
                payroll.getDeductions() < 0) {

            throw new IllegalArgumentException(
                    "Salary components cannot be negative");
        }

        double totalEarnings = payroll.getBasicSalary()
                + payroll.getHra()
                + payroll.getAllowances();

        if (payroll.getDeductions() > totalEarnings) {
            throw new IllegalArgumentException(
                    "Deductions cannot exceed total earnings");
        }

        payroll.setNetSalary(
                calculateNetSalary(
                        payroll.getBasicSalary(),
                        payroll.getHra(),
                        payroll.getAllowances(),
                        payroll.getDeductions()
                )
        );

        return payrollRepository.save(payroll);
    }

    // Get All Payroll Records
    public List<Payroll> getAllPayroll() {
        return payrollRepository.findAll();
    }

    // Get Payroll By ID
    public Optional<Payroll> getPayrollById(Long id) {
        return payrollRepository.findById(id);
    }

    // Get Payroll By Employee
    public List<Payroll> getPayrollByEmployee(Long employeeId) {
        return payrollRepository.findByEmployeeId(employeeId);
    }

    // Get Payroll By Month
    public List<Payroll> getPayrollByMonth(String month) {
        return payrollRepository.findByMonth(month);
    }

    // Get Payroll By Status
    public List<Payroll> getPayrollByStatus(String status) {
        return payrollRepository.findByPaymentStatus(status);
    }

    // Update Payment Status
    public Payroll updatePaymentStatus(Long id, String status) {

        if (!"PAID".equals(status) &&
                !"PENDING".equals(status)) {

            throw new IllegalArgumentException(
                    "Invalid Payment Status");
        }

        Payroll payroll = payrollRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Payroll Not Found"));

        payroll.setPaymentStatus(status);

        return payrollRepository.save(payroll);
    }

    // Delete Payroll
    public void deletePayroll(Long id) {
        payrollRepository.deleteById(id);
    }

    // Count Payroll Records
    public long countPayrollRecords() {
        return payrollRepository.count();
    }

    // Count Paid Salaries
    public long countPaidPayroll() {
        return payrollRepository.countByPaymentStatus("PAID");
    }

    // Count Pending Salaries
    public long countPendingPayroll() {
        return payrollRepository.countByPaymentStatus("PENDING");
    }
}
