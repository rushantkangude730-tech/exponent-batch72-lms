package com.exponent.lms.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.exponent.lms.dto.request.CreateRoleRequest;
import com.exponent.lms.dto.request.UpdateRoleRequest;
import com.exponent.lms.dto.response.RoleResponse;
import com.exponent.lms.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    Role toEntity(CreateRoleRequest request);

    Role toEntity(UpdateRoleRequest request);

    RoleResponse toResponse(Role role);

    List<RoleResponse> toResponseList(List<Role> roles);

}