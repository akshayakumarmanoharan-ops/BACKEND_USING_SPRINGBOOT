package com.example.demo.repository;

import com.example.demo.entity.MembershipType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface MembershipTypeRepository extends JpaRepository<MembershipType, Long> {
    
    List<MembershipType> findByTypeNameContainingIgnoreCase(String typeName);
    
    List<MembershipType> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    List<MembershipType> findByPriceLessThan(BigDecimal price);
    
    List<MembershipType> findByDurationInMonthsGreaterThan(Integer months);
    
    @Query("SELECT mt FROM MembershipType mt WHERE mt.price <= :maxPrice AND mt.durationInMonths >= :minDuration")
    List<MembershipType> findByPriceAndDuration(@Param("maxPrice") BigDecimal maxPrice, @Param("minDuration") Integer minDuration);
}