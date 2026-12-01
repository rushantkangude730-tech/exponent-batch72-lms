package com.exponent.lms.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.service.BranchService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/branch")
@Slf4j
public class BranchController {
	
	@Autowired
	public BranchService branchService;
	
	@PostMapping("/registerBranch")
	public ResponseEntity<?> registerBranch(@Valid @RequestBody CreateBranchRequest branchRequest)
	{
		log.info("Rest Request receive for Branch Registration: Branch Name {}" , branchRequest.getBranchName());
	
		branchService.createBranch(branchRequest);
		
		return ResponseEntity.ok("Branch Saved");
	
	}
	
	

}
