package com.example.demo.controller;

import com.example.demo.dto.MembershipTypeDTO;
import com.example.demo.service.MembershipTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/membership-types")
@RequiredArgsConstructor
public class MembershipTypeController {
    
    private final MembershipTypeService membershipTypeService;
    
    @PostMapping
    public ResponseEntity<MembershipTypeDTO> createMembershipType(@Valid @RequestBody MembershipTypeDTO dto) {
        MembershipTypeDTO created = membershipTypeService.createMembershipType(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MembershipTypeDTO> getMembershipTypeById(@PathVariable Long id) {
        MembershipTypeDTO membershipType = membershipTypeService.getMembershipTypeById(id);
        return ResponseEntity.ok(membershipType);
    }
    
    @GetMapping
    public ResponseEntity<List<MembershipTypeDTO>> getAllMembershipTypes(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) BigDecimal priceLessThan,
            @RequestParam(required = false) Integer durationGreaterThan) {
        
        List<MembershipTypeDTO> membershipTypes;
        
        if (name != null && !name.isEmpty()) {
            membershipTypes = membershipTypeService.getMembershipTypesByName(name);
        } else if (minPrice != null && maxPrice != null) {
            membershipTypes = membershipTypeService.getMembershipTypesByPriceRange(minPrice, maxPrice);
        } else if (priceLessThan != null) {
            membershipTypes = membershipTypeService.getMembershipTypesByPriceLessThan(priceLessThan);
        } else if (durationGreaterThan != null) {
            membershipTypes = membershipTypeService.getMembershipTypesByDurationGreaterThan(durationGreaterThan);
        } else {
            membershipTypes = membershipTypeService.getAllMembershipTypes();
        }
        
        return ResponseEntity.ok(membershipTypes);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MembershipTypeDTO> updateMembershipType(@PathVariable Long id, @Valid @RequestBody MembershipTypeDTO dto) {
        MembershipTypeDTO updated = membershipTypeService.updateMembershipType(id, dto);
        return ResponseEntity.ok(updated);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMembershipType(@PathVariable Long id) {
        membershipTypeService.deleteMembershipType(id);
        return ResponseEntity.noContent().build();
    }
}