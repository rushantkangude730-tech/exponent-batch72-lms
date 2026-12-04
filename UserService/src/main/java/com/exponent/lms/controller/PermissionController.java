package com.exponent.lms.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exponent.lms.dto.request.CreatePermissionRequest;
import com.exponent.lms.dto.request.UpdatePermissionRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.PermissionResponse;
import com.exponent.lms.service.PermissionService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/permissions")
@RequiredArgsConstructor
@Slf4j
public class PermissionController {

    private final PermissionService permissionService;

    @PostMapping
    public ResponseEntity<PermissionResponse> createPermission(
            @Valid @RequestBody CreatePermissionRequest request) {

        log.info("REST Request : Create Permission");

        PermissionResponse response =
                permissionService.createPermission(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PermissionResponse> getPermissionById(
            @PathVariable Long id) {

        log.info("REST Request : Get Permission {}", id);

        return ResponseEntity.ok(
                permissionService.getPermissionById(id));
    }

    @GetMapping
    public ResponseEntity<List<PermissionResponse>> getAllPermissions() {

        log.info("REST Request : Get All Permissions");

        return ResponseEntity.ok(
                permissionService.getAllPermissions());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PermissionResponse> updatePermission(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePermissionRequest request) {

        log.info("REST Request : Update Permission {}", id);

        return ResponseEntity.ok(
                permissionService.updatePermission(id, request));
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse> activatePermission(
            @PathVariable Long id) {

        log.info("REST Request : Activate Permission {}", id);

        return ResponseEntity.ok(
                permissionService.activatePermission(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse> deactivatePermission(
            @PathVariable Long id) {

        log.info("REST Request : Deactivate Permission {}", id);

        return ResponseEntity.ok(
                permissionService.deactivatePermission(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deletePermission(
            @PathVariable Long id) {

        log.info("REST Request : Delete Permission {}", id);

        return ResponseEntity.ok(
                permissionService.deletePermission(id));
    }

}