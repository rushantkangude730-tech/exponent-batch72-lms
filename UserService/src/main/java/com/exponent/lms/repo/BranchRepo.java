package com.exponent.lms.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exponent.lms.entity.Branch;

@Repository
public interface BranchRepo extends JpaRepository<Branch, Long> {
	
	
	boolean existsByBranchNameIgnoreCaseAndCityIgnoreCase(String branchName, String city);

    boolean existsByIfscCode(String ifscCode);

    boolean existsByEmail(String email);

    boolean existsByPhoneNumber(String phoneNumber);

    Optional<Branch> findByBranchCode(String branchCode);
}
