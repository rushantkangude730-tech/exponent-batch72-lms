package com.exponent.lms.service;

import java.util.List;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.dto.request.UpdateBranchRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.BranchResponse;

public interface BranchService {

    BranchResponse createBranch(CreateBranchRequest request);

    BranchResponse updateBranch(Long id, UpdateBranchRequest request);

    BranchResponse getBranchById(Long id);

    List<BranchResponse> getAllBranches();

    ApiResponse deleteBranch(Long id);

    ApiResponse activateBranch(Long id);

    ApiResponse deactivateBranch(Long id);

}
