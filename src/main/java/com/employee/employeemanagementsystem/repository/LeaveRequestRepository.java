
package com.employee.employeemanagementsystem.repository;

import com.employee.employeemanagementsystem.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByStatus(String status);

    List<LeaveRequest> findByEmployeeId(Long employeeId);

    long countByStatus(String status);
}
