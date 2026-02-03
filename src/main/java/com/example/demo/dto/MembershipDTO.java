package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MembershipDTO {
    private Long membershipId;
    
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    
    @NotNull(message = "End date is required")
    private LocalDate endDate;
    
    @NotNull(message = "Member ID is required")
    private Long memberId;
    
    @NotNull(message = "Membership type ID is required")
    private Long membershipTypeId;
    
    private String memberName;
    private String membershipTypeName;
    private String status;
}