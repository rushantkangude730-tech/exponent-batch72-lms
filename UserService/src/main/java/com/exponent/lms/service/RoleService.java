package com.exponent.lms.service;

import java.util.List;

import com.exponent.lms.dto.request.CreateRoleRequest;
import com.exponent.lms.dto.request.UpdateRoleRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.RoleResponse;

public interface RoleService {

    RoleResponse createRole(CreateRoleRequest request);

    RoleResponse updateRole(Long id, UpdateRoleRequest request);

    RoleResponse getRoleById(Long id);

    List<RoleResponse> getAllRoles();

    ApiResponse activateRole(Long id);

    ApiResponse deactivateRole(Long id);

    ApiResponse deleteRole(Long id);

}