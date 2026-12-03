package com.exponent.lms.mapper;

import org.mapstruct.Mapper;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.dto.request.UpdateBranchRequest;
import com.exponent.lms.dto.response.BranchResponse;
import com.exponent.lms.entity.Branch;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    Branch toEntity(CreateBranchRequest request);

    Branch toEntity(UpdateBranchRequest request);

    BranchResponse toResponse(Branch branch);

}
