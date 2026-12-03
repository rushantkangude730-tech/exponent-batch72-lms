package com.exponent.lms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.dto.request.UpdateBranchRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.BranchResponse;
import com.exponent.lms.entity.Branch;
import com.exponent.lms.exception.DuplicateResourceException;
import com.exponent.lms.exception.ResourceNotFoundException;
import com.exponent.lms.mapper.BranchMapper;
import com.exponent.lms.repo.BranchRepository;
import com.exponent.lms.service.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class BranchServiceImpl implements BranchService {

	private final BranchRepository branchRepository;
	private final BranchMapper branchMapper;

	@Override
	public BranchResponse createBranch(CreateBranchRequest request) {
		return null;

		// add log


		// check if Branch code already Exist

		// check if IFSC already Exist


		// check if email already exist


		// check if phone number already exist


		// Map request to Entity
		

		// branch set active true

		// save branch and take branch in return
		

		// add log for successful
		
		

		// return branch response
		 
	}

	@Override
	public BranchResponse updateBranch(Long id, UpdateBranchRequest request) {

		log.info("Updating branch with id : {}", id);

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found with id : " + id));

		if (!branch.getIfscCode().equals(request.getIfscCode())
				&& branchRepository.existsByIfscCode(request.getIfscCode())) {

			throw new DuplicateResourceException("IFSC Code already exists.");
		}

		if (!branch.getEmail().equals(request.getEmail()) && branchRepository.existsByEmail(request.getEmail())) {

			throw new DuplicateResourceException("Email already exists.");
		}

		if (!branch.getPhoneNumber().equals(request.getPhoneNumber())
				&& branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {

			throw new DuplicateResourceException("Phone Number already exists.");
		}

		branch.setBranchName(request.getBranchName());
		branch.setIfscCode(request.getIfscCode());
		branch.setEmail(request.getEmail());
		branch.setPhoneNumber(request.getPhoneNumber());
		branch.setManagerName(request.getManagerName());
		branch.setAddressLine1(request.getAddressLine1());
		branch.setAddressLine2(request.getAddressLine2());
		branch.setCity(request.getCity());
		branch.setState(request.getState());
		branch.setCountry(request.getCountry());
		branch.setPinCode(request.getPinCode());

		branch = branchRepository.save(branch);

		log.info("Branch updated successfully with id : {}", id);

		return branchMapper.toResponse(branch);
	}

	@Override
	@Transactional(readOnly = true)
	public BranchResponse getBranchById(Long id) {

		log.info("Fetching branch with id : {}", id);

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found with id : " + id));

		return branchMapper.toResponse(branch);
	}

	@Override
	@Transactional(readOnly = true)
	public List<BranchResponse> getAllBranches() {

		log.info("Fetching all branches");

		return branchRepository.findAll().stream().map(branchMapper::toResponse).collect(Collectors.toList());
	}

	@Override
	public ApiResponse deleteBranch(Long id) {

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found with id : " + id));

		branch.setActive(false);

		branchRepository.save(branch);

		log.info("Branch soft deleted with id : {}", id);

		return ApiResponse.builder().status(200).message("Branch deleted successfully.").timestamp(LocalDateTime.now())
				.build();
	}

	@Override
	public ApiResponse activateBranch(Long id) {

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found with id : " + id));

		branch.setActive(true);

		branchRepository.save(branch);

		log.info("Branch activated with id : {}", id);

		return ApiResponse.builder().status(200).message("Branch activated successfully.")
				.timestamp(LocalDateTime.now()).build();
	}

	@Override
	public ApiResponse deactivateBranch(Long id) {

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Branch not found with id : " + id));

		branch.setActive(false);

		branchRepository.save(branch);

		log.info("Branch deactivated with id : {}", id);

		return ApiResponse.builder().status(200).message("Branch deactivated successfully.")
				.timestamp(LocalDateTime.now()).build();
	}

}