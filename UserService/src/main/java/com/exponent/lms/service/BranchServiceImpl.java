package com.exponent.lms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.entity.Branch;
import com.exponent.lms.exception.DuplicateResourceException;
import com.exponent.lms.mapper.BranchMapper;
import com.exponent.lms.repo.BranchRepo;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BranchServiceImpl implements BranchService {
	

	@Autowired
	public BranchMapper branchMapper;

	@Autowired
	public BranchRepo branchRepo;

	@Override
	public void createBranch(CreateBranchRequest branchRequest) {
		
		if(branchRepo.existsByBranchNameIgnoreCaseAndCityIgnoreCase
		(branchRequest.getBranchName(), branchRequest.getCity())) {
			throw new DuplicateResourceException("Branch with this name is already exist");
		}
		
		String ifscCode = branchRequest.getIfscCode().trim().toUpperCase();

		if(branchRepo.existsByIfscCode(ifscCode)) {
			// throw
		}
		
		Branch branch = branchMapper.toEntity(branchRequest);
		
		branch.setIfscCode(ifscCode);
		
		branch.setActive(true);
		
		Branch savedBranch = branchRepo.save(branch);
		
		String branchCode = String.format("BR-06%d", savedBranch.getId());
		
		savedBranch.setBranchCode(branchCode);
		
		branchRepo.save(savedBranch);
		
	}

}
