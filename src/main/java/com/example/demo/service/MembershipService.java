package com.example.demo.service;

import com.example.demo.dto.MembershipDTO;
import com.example.demo.entity.Member;
import com.example.demo.entity.Membership;
import com.example.demo.entity.MembershipType;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.MembershipRepository;
import com.example.demo.repository.MembershipTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipService {
    
    private final MembershipRepository membershipRepository;
    private final MemberRepository memberRepository;
    private final MembershipTypeRepository membershipTypeRepository;
    
    public MembershipDTO createMembership(MembershipDTO dto) {
        Member member = memberRepository.findById(dto.getMemberId())
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + dto.getMemberId()));
        
        MembershipType membershipType = membershipTypeRepository.findById(dto.getMembershipTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Membership type not found with id: " + dto.getMembershipTypeId()));
        
        Membership membership = new Membership();
        membership.setStartDate(dto.getStartDate());
        membership.setEndDate(dto.getEndDate());
        membership.setMember(member);
        membership.setMembershipType(membershipType);
        
        Membership saved = membershipRepository.save(membership);
        return convertToDTO(saved);
    }
    
    public MembershipDTO getMembershipById(Long id) {
        Membership membership = membershipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with id: " + id));
        return convertToDTO(membership);
    }
    
    public List<MembershipDTO> getAllMemberships() {
        return membershipRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipDTO> getMembershipsByStatus(String status) {
        LocalDate currentDate = LocalDate.now();
        List<Membership> memberships;
        
        switch (status.toLowerCase()) {
            case "active":
                memberships = membershipRepository.findActiveMemberships(currentDate);
                break;
            case "expired":
                memberships = membershipRepository.findExpiredMemberships(currentDate);
                break;
            case "current":
                memberships = membershipRepository.findCurrentMemberships(currentDate);
                break;
            default:
                memberships = membershipRepository.findAll();
        }
        
        return memberships.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MembershipDTO> getMembershipsByMember(Long memberId) {
        return membershipRepository.findByMemberMemberId(memberId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public MembershipDTO updateMembership(Long id, MembershipDTO dto) {
        Membership membership = membershipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with id: " + id));
        
        if (dto.getMemberId() != null) {
            Member member = memberRepository.findById(dto.getMemberId())
                    .orElseThrow(() -> new ResourceNotFoundException("Member not found with id: " + dto.getMemberId()));
            membership.setMember(member);
        }
        
        if (dto.getMembershipTypeId() != null) {
            MembershipType membershipType = membershipTypeRepository.findById(dto.getMembershipTypeId())
                    .orElseThrow(() -> new ResourceNotFoundException("Membership type not found with id: " + dto.getMembershipTypeId()));
            membership.setMembershipType(membershipType);
        }
        
        membership.setStartDate(dto.getStartDate());
        membership.setEndDate(dto.getEndDate());
        
        Membership updated = membershipRepository.save(membership);
        return convertToDTO(updated);
    }
    
    public void deleteMembership(Long id) {
        if (!membershipRepository.existsById(id)) {
            throw new ResourceNotFoundException("Membership not found with id: " + id);
        }
        membershipRepository.deleteById(id);
    }
    
    public boolean validateMembership(Long membershipId) {
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with id: " + membershipId));
        
        LocalDate currentDate = LocalDate.now();
        return !membership.getStartDate().isAfter(currentDate) && !membership.getEndDate().isBefore(currentDate);
    }
    
    private MembershipDTO convertToDTO(Membership membership) {
        MembershipDTO dto = new MembershipDTO();
        dto.setMembershipId(membership.getMembershipId());
        dto.setStartDate(membership.getStartDate());
        dto.setEndDate(membership.getEndDate());
        dto.setMemberId(membership.getMember().getMemberId());
        dto.setMembershipTypeId(membership.getMembershipType().getTypeId());
        dto.setMemberName(membership.getMember().getName());
        dto.setMembershipTypeName(membership.getMembershipType().getTypeName());
        
        LocalDate currentDate = LocalDate.now();
        if (membership.getEndDate().isBefore(currentDate)) {
            dto.setStatus("EXPIRED");
        } else if (membership.getStartDate().isAfter(currentDate)) {
            dto.setStatus("FUTURE");
        } else {
            dto.setStatus("ACTIVE");
        }
        
        return dto;
    }
}