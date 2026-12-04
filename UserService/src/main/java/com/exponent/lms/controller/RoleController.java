package com.exponent.lms.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.exponent.lms.dto.request.CreateRoleRequest;
import com.exponent.lms.dto.request.UpdateRoleRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.RoleResponse;
import com.exponent.lms.service.RoleService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
@Slf4j
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<RoleResponse> createRole(
            @Valid @RequestBody CreateRoleRequest request) {

        log.info("REST Request : Create Role");

        RoleResponse response = roleService.createRole(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable Long id) {

        log.info("REST Request : Get Role {}", id);

        return ResponseEntity.ok(
                roleService.getRoleById(id));
    }

    @GetMapping
    public ResponseEntity<List<RoleResponse>> getAllRoles() {

        log.info("REST Request : Get All Roles");

        return ResponseEntity.ok(
                roleService.getAllRoles());
    }

 
    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody UpdateRoleRequest request) {

        log.info("REST Request : Update Role {}", id);

        return ResponseEntity.ok(
                roleService.updateRole(id, request));
    }


    @PatchMapping("/{id}/activate")
    public ResponseEntity<ApiResponse> activateRole(
            @PathVariable Long id) {

        log.info("REST Request : Activate Role {}", id);

        return ResponseEntity.ok(
                roleService.activateRole(id));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse> deactivateRole(
            @PathVariable Long id) {

        log.info("REST Request : Deactivate Role {}", id);

        return ResponseEntity.ok(
                roleService.deactivateRole(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteRole(
            @PathVariable Long id) {

        log.info("REST Request : Delete Role {}", id);

        return ResponseEntity.ok(
                roleService.deleteRole(id));
    }

}