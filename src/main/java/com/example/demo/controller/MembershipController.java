package com.example.demo.controller;

import com.example.demo.dto.MembershipDTO;
import com.example.demo.service.MembershipService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memberships")
@RequiredArgsConstructor
public class MembershipController {
    
    private final MembershipService membershipService;
    
    @PostMapping
    public ResponseEntity<MembershipDTO> createMembership(@Valid @RequestBody MembershipDTO dto) {
        MembershipDTO created = membershipService.createMembership(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipDTO> getMembershipById(@PathVariable Long id) {
        MembershipDTO membership = membershipService.getMembershipById(id);
        return ResponseEntity.ok(membership);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipDTO>> getAllMemberships(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long memberId) {
        
        List<MembershipDTO> memberships;
        
        if (status != null && !status.isEmpty()) {
            memberships = membershipService.getMembershipsByStatus(status);
        } else if (memberId != null) {
            memberships = membershipService.getMembershipsByMember(memberId);
        } else {
            memberships = membershipService.getAllMemberships();
        }
        
        return ResponseEntity.ok(memberships);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipDTO> updateMembership(@PathVariable Long id, @Valid @RequestBody MembershipDTO dto) {
        MembershipDTO updated = membershipService.updateMembership(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMembership(@PathVariable Long id) {
        membershipService.deleteMembership(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/{id}/validate")
    public ResponseEntity<Boolean> validateMembership(@PathVariable Long id) {
        boolean isValid = membershipService.validateMembership(id);
        return ResponseEntity.ok(isValid);
    }
}