package com.example.demo.repository;

import com.example.demo.entity.Membership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    
    List<Membership> findByMemberMemberId(Long memberId);
    
    List<Membership> findByMembershipTypeTypeName(String typeName);
    
    @Query("SELECT m FROM Membership m WHERE m.endDate >= :currentDate")
    List<Membership> findActiveMemberships(@Param("currentDate") LocalDate currentDate);
    
    @Query("SELECT m FROM Membership m WHERE m.endDate < :currentDate")
    List<Membership> findExpiredMemberships(@Param("currentDate") LocalDate currentDate);
    
    @Query("SELECT m FROM Membership m WHERE m.startDate <= :currentDate AND m.endDate >= :currentDate")
    List<Membership> findCurrentMemberships(@Param("currentDate") LocalDate currentDate);
}