package com.exponent.lms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exponent.lms.dto.request.CreateRoleRequest;
import com.exponent.lms.dto.request.UpdateRoleRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.RoleResponse;
import com.exponent.lms.entity.Role;
import com.exponent.lms.exception.DuplicateResourceException;
import com.exponent.lms.exception.ResourceNotFoundException;
import com.exponent.lms.mapper.RoleMapper;
import com.exponent.lms.repo.RoleRepository;
import com.exponent.lms.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    @Override
    public RoleResponse createRole(CreateRoleRequest request) {

        log.info("Creating role : {}", request.getRoleName());

        if (roleRepository.existsByRoleName(request.getRoleName())) {
            throw new DuplicateResourceException(
                    "Role already exists : " + request.getRoleName());
        }

        Role role = roleMapper.toEntity(request);

        role.setActive(true);

        role = roleRepository.save(role);

        log.info("Role created successfully with id : {}", role.getId());

        return roleMapper.toResponse(role);
    }

    @Override
    public RoleResponse updateRole(Long id,
                                   UpdateRoleRequest request) {

        log.info("Updating role : {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        if (!role.getRoleName().equals(request.getRoleName())
                && roleRepository.existsByRoleName(request.getRoleName())) {

            throw new DuplicateResourceException(
                    "Role already exists : " + request.getRoleName());
        }

        role.setRoleName(request.getRoleName());
        role.setDescription(request.getDescription());

        role = roleRepository.save(role);

        log.info("Role updated successfully : {}", id);

        return roleMapper.toResponse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public RoleResponse getRoleById(Long id) {

        log.info("Fetching role : {}", id);

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        return roleMapper.toResponse(role);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {

        log.info("Fetching all roles");

        return roleRepository.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ApiResponse activateRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(true);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role activated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deactivateRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(false);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role deactivated successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Override
    public ApiResponse deleteRole(Long id) {

        Role role = roleRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Role not found with id : " + id));

        role.setActive(false);

        roleRepository.save(role);

        return ApiResponse.builder()
                .status(200)
                .message("Role deleted successfully.")
                .timestamp(LocalDateTime.now())
                .build();
    }

}