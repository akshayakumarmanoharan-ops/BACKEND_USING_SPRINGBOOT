package com.example.demo.service;

import com.example.demo.dto.MembershipTypeDTO;
import com.example.demo.entity.MembershipType;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.MembershipTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipTypeService {
    
    private final MembershipTypeRepository membershipTypeRepository;
    
    public MembershipTypeDTO createMembershipType(MembershipTypeDTO dto) {
        MembershipType membershipType = new MembershipType();
        membershipType.setTypeName(dto.getTypeName());
        membershipType.setPrice(dto.getPrice());
        membershipType.setDurationInMonths(dto.getDurationInMonths());
        
        MembershipType saved = membershipTypeRepository.save(membershipType);
        return convertToDTO(saved);
    }
    
    public MembershipTypeDTO getMembershipTypeById(Long id) {
        MembershipType membershipType = membershipTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership type not found with id: " + id));
        return convertToDTO(membershipType);
    }
    
    public List<MembershipTypeDTO> getAllMembershipTypes() {
        return membershipTypeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipTypeDTO> getMembershipTypesByName(String name) {
        return membershipTypeRepository.findByTypeNameContainingIgnoreCase(name).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipTypeDTO> getMembershipTypesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return membershipTypeRepository.findByPriceBetween(minPrice, maxPrice).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipTypeDTO> getMembershipTypesByPriceLessThan(BigDecimal price) {
        return membershipTypeRepository.findByPriceLessThan(price).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipTypeDTO> getMembershipTypesByDurationGreaterThan(Integer months) {
        return membershipTypeRepository.findByDurationInMonthsGreaterThan(months).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MembershipTypeDTO updateMembershipType(Long id, MembershipTypeDTO dto) {
        MembershipType membershipType = membershipTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership type not found with id: " + id));
        
        membershipType.setTypeName(dto.getTypeName());
        membershipType.setPrice(dto.getPrice());
        membershipType.setDurationInMonths(dto.getDurationInMonths());
        
        MembershipType updated = membershipTypeRepository.save(membershipType);
        return convertToDTO(updated);
    }
    
    public void deleteMembershipType(Long id) {
        if (!membershipTypeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Membership type not found with id: " + id);
        }
        membershipTypeRepository.deleteById(id);
    }
    
    private MembershipTypeDTO convertToDTO(MembershipType membershipType) {
        return new MembershipTypeDTO(
                membershipType.getTypeId(),
                membershipType.getTypeName(),
                membershipType.getPrice(),
                membershipType.getDurationInMonths()
        );
    }
}