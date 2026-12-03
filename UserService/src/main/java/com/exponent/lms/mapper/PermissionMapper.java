package com.exponent.lms.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Service;

import com.exponent.lms.dto.request.CreatePermissionRequest;
import com.exponent.lms.dto.request.UpdatePermissionRequest;
import com.exponent.lms.dto.response.PermissionResponse;
import com.exponent.lms.entity.Permission;

@Mapper(componentModel = "spring")
@Service
public interface PermissionMapper {

    Permission toEntity(CreatePermissionRequest request);

    Permission toEntity(UpdatePermissionRequest request);

    PermissionResponse toResponse(Permission permission);

    List<PermissionResponse> toResponseList(List<Permission> permissions);

}