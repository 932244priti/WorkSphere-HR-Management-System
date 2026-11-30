
package com.employee.employeemanagementsystem.repository;

import com.employee.employeemanagementsystem.entity.Payroll;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

    List<Payroll> findByEmployeeId(Long employeeId);

    List<Payroll> findByMonth(String month);

    List<Payroll> findByPaymentStatus(String paymentStatus);

    boolean existsByEmployeeIdAndMonth(Long employeeId, String month);

    long countByPaymentStatus(String paymentStatus);

}
