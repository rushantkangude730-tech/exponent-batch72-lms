package com.exponent.lms.service;

import java.util.List;

import com.exponent.lms.dto.request.CreatePermissionRequest;
import com.exponent.lms.dto.request.UpdatePermissionRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.PermissionResponse;

public interface PermissionService {

    PermissionResponse createPermission(CreatePermissionRequest request);

    PermissionResponse updatePermission(Long id, UpdatePermissionRequest request);

    PermissionResponse getPermissionById(Long id);

    List<PermissionResponse> getAllPermissions();

    ApiResponse activatePermission(Long id);

    ApiResponse deactivatePermission(Long id);

    ApiResponse deletePermission(Long id);

}