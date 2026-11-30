
package com.employee.employeemanagementsystem.service;

import com.employee.employeemanagementsystem.entity.Attendance;
import com.employee.employeemanagementsystem.repository.AttendanceRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceService(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
    }

    // Save Attendance
    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    // Get All Attendance
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    // Get Attendance By ID
    public Optional<Attendance> getAttendanceById(Long id) {
        return attendanceRepository.findById(id);
    }

    // Get Attendance By Date
    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRepository.findByAttendanceDate(date);
    }

    // Get Attendance By Employee
    public List<Attendance> getAttendanceByEmployee(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    // Get Employee Attendance By Date
    public Optional<Attendance> getEmployeeAttendanceByDate(
            Long employeeId, LocalDate date) {

        return attendanceRepository
                .findByEmployeeIdAndAttendanceDate(employeeId, date)
                .stream()
                .findFirst();
    }

    // Delete Attendance
    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }

    // Count Present Employees
    public long countPresent() {
        return attendanceRepository.countByStatus("Present");
    }

    // Count Absent Employees
    public long countAbsent() {
        return attendanceRepository.countByStatus("Absent");
    }

    // Count Half Day Employees
    public long countHalfDay() {
        return attendanceRepository.countByStatus("Half Day");
    }
}
