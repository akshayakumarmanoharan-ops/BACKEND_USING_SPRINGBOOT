package com.example.demo.config;

import com.example.demo.entity.Member;
import com.example.demo.entity.MembershipType;
import com.example.demo.repository.MemberRepository;
import com.example.demo.repository.MembershipTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final MemberRepository memberRepository;
    private final MembershipTypeRepository membershipTypeRepository;
    
    @Override
    public void run(String... args) throws Exception {
        if (memberRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create membership types
        MembershipType basic = new MembershipType();
        basic.setTypeName("Basic");
        basic.setPrice(new BigDecimal("29.99"));
        basic.setDurationInMonths(1);
        membershipTypeRepository.save(basic);
        
        MembershipType premium = new MembershipType();
        premium.setTypeName("Premium");
        premium.setPrice(new BigDecimal("49.99"));
        premium.setDurationInMonths(3);
        membershipTypeRepository.save(premium);
        
        MembershipType annual = new MembershipType();
        annual.setTypeName("Annual");
        annual.setPrice(new BigDecimal("299.99"));
        annual.setDurationInMonths(12);
        membershipTypeRepository.save(annual);
        
        // Create sample members
        Member member1 = new Member();
        member1.setName("John Doe");
        member1.setEmail("john.doe@example.com");
        memberRepository.save(member1);
        
        Member member2 = new Member();
        member2.setName("Jane Smith");
        member2.setEmail("jane.smith@example.com");
        memberRepository.save(member2);
        
        System.out.println("Sample data initialized successfully!");
    }
}