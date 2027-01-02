package com.erp.hr;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Clock in and out record (M-HR-004). Overtime is derived against the shift rules.
 */
@Entity(name = "HrAttendance")
@Table(name = "hr_attendance")
public class HrAttendance extends BaseEntity {

    @Column(name = "employee_id", nullable = false)
    public Long employeeId;

    @Column(name = "attendance_date", nullable = false)
    public LocalDate attendanceDate;

    @Column(name = "check_in")
    public Instant checkIn;

    @Column(name = "check_out")
    public Instant checkOut;

    @Column(name = "shift_name", length = 40)
    public String shiftName;

    @Column(name = "hours_worked", precision = 9, scale = 6)
    public BigDecimal hoursWorked;

    @Column(name = "overtime_hours", precision = 9, scale = 6)
    public BigDecimal overtimeHours;

    /**
     * PRESENT, ABSENT, LATE, HALF_DAY, LEAVE.
     */
    @Column(name = "status", length = 20)
    public String status;

    @Column(name = "notes")
    public String notes;

}
