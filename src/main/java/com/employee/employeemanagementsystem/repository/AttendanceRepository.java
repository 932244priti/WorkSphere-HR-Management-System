
package com.employee.employeemanagementsystem.repository;

import com.employee.employeemanagementsystem.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    // Get attendance by date
    List<Attendance> findByAttendanceDate(LocalDate date);

    // Get attendance by employee
    List<Attendance> findByEmployeeId(Long employeeId);

    // Get attendance by employee and date
    List<Attendance> findByEmployeeIdAndAttendanceDate(
            Long employeeId, LocalDate date);

    // Count attendance by status
    long countByStatus(String status);
}
