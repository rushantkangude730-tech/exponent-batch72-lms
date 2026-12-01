package com.exponent.lms.mapper;

import org.mapstruct.Mapper;

import com.exponent.lms.dto.request.CreateBranchRequest;
import com.exponent.lms.entity.Branch;

@Mapper(componentModel = "spring")
public interface BranchMapper {
	
	public Branch toEntity(CreateBranchRequest branchRequest);

}
