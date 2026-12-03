package com.exponent.lms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exponent.lms.dto.request.CreatePermissionRequest;
import com.exponent.lms.dto.request.UpdatePermissionRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.PermissionResponse;
import com.exponent.lms.entity.Permission;
import com.exponent.lms.exception.DuplicateResourceException;
import com.exponent.lms.exception.ResourceNotFoundException;
import com.exponent.lms.mapper.PermissionMapper;
import com.exponent.lms.repo.PermissionRepository;
import com.exponent.lms.service.PermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class PermissionServiceImpl implements PermissionService {

	@Autowired
    private PermissionRepository permissionRepository;
	
	@Autowired
    private PermissionMapper permissionMapper;

    @Override
    public PermissionResponse createPermission(CreatePermissionRequest request) {

        log.info("Creating Permission : {}", request.getPermissionName());

        if (permissionRepository.existsByPermissionName(request.getPermissionName())) {
            throw new DuplicateResourceException(
                    "Permission already exists : " + request.getPermissionName());
        }

        Permission permission = permissionMapper.toEntity(request);

        permission.setActive(true);

        permission = permissionRepository.save(permission);

        log.info("Permission created successfully with id : {}", permission.getId());

        return permissionMapper.toResponse(permission);
    }

    @Override
    public PermissionResponse updatePermission(Long id,
                                               UpdatePermissionRequest request) {

        log.info("Updating Permission : {}", id);

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Permission not found with id : " + id));

        if (!permission.getPermissionName().equals(request.getPermissionName())
                && permissionRepository.existsByPermissionName(request.getPermissionName())) {

            throw new DuplicateResourceException(
                    "Permission already exists : " + request.getPermissionName());
        }

        permission.setPermissionName(request.getPermissionName());
        permission.setModuleName(request.getModuleName());
        permission.setDescription(request.getDescription());

        permission = permissionRepository.save(permission);

        log.info("Permission updated successfully : {}", id);

        return permissionMapper.toResponse(permission);
    }

    @Override
    @Transactional(readOnly = true)
    public PermissionResponse getPermissionById(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Permission not found with id : " + id));

        return permissionMapper.toResponse(permission);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PermissionResponse> getAllPermissions() {

        return permissionRepository.findAll()
                .stream()
                .map(permissionMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse activatePermission(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Permission not found with id : " + id));

        permission.setActive(true);

        permissionRepository.save(permission);

        return ApiResponse.builder()
                .status(200)
                .message("Permission activated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deactivatePermission(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Permission not found with id : " + id));

        permission.setActive(false);

        permissionRepository.save(permission);

        return ApiResponse.builder()
                .status(200)
                .message("Permission deactivated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deletePermission(Long id) {

        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Permission not found with id : " + id));

        permission.setActive(false);

        permissionRepository.save(permission);

        return ApiResponse.builder()
                .status(200)
                .message("Permission deleted successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

}