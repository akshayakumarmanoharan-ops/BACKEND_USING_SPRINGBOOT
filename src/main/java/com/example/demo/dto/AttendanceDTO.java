package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceDTO {
    private Long attendanceId;
    
    @NotNull(message = "Date is required")
    private LocalDate date;
    
    @NotNull(message = "Check-in time is required")
    private LocalTime checkInTime;
    
    private LocalTime checkOutTime;
    
    @NotNull(message = "Member ID is required")
    private Long memberId;
    
    private String memberName;
}