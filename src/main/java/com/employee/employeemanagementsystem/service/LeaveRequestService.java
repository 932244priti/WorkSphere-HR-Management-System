
package com.employee.employeemanagementsystem.service;

import com.employee.employeemanagementsystem.entity.LeaveRequest;
import com.employee.employeemanagementsystem.repository.LeaveRequestRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;

    public LeaveRequestService(
            LeaveRequestRepository leaveRequestRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
    }

    // Apply Leave
    public LeaveRequest saveLeaveRequest(LeaveRequest leaveRequest) {
        if (leaveRequest.getAppliedDate() == null) {
            leaveRequest.setAppliedDate(LocalDate.now());
        }

        if (leaveRequest.getStatus() == null ||
                leaveRequest.getStatus().isBlank()) {
            leaveRequest.setStatus("PENDING");
        }

        return leaveRequestRepository.save(leaveRequest);
    }

    // Get All Leave Requests
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    // Get Leave By ID
    public Optional<LeaveRequest> getLeaveById(Long id) {
        return leaveRequestRepository.findById(id);
    }

    // Get Leaves By Status
    public List<LeaveRequest> getLeavesByStatus(String status) {
        return leaveRequestRepository.findByStatus(status);
    }

    // Get Employee Leaves
    public List<LeaveRequest> getLeavesByEmployee(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }

    // Approve or Reject Leave
    public LeaveRequest updateLeaveStatus(Long id, String status) {

        LeaveRequest leaveRequest = leaveRequestRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Leave Request Not Found"));

        if (!status.equals("APPROVED") &&
                !status.equals("REJECTED")) {
            throw new IllegalArgumentException("Invalid leave status");
        }

        leaveRequest.setStatus(status);

        return leaveRequestRepository.save(leaveRequest);
    }

    // Delete Leave
    public void deleteLeave(Long id) {
        leaveRequestRepository.deleteById(id);
    }

    // Count Pending Leaves
    public long countPendingLeaves() {
        return leaveRequestRepository.countByStatus("PENDING");
    }

    // Count Approved Leaves
    public long countApprovedLeaves() {
        return leaveRequestRepository.countByStatus("APPROVED");
    }

    // Count Rejected Leaves
    public long countRejectedLeaves() {
        return leaveRequestRepository.countByStatus("REJECTED");
    }
}
