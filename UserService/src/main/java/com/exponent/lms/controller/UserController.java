package com.exponent.lms.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exponent.lms.dto.request.AssignRoleRequest;
import com.exponent.lms.dto.request.UserRegistrationRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.UserAuthResponse;
import com.exponent.lms.dto.response.UserResponse;
import com.exponent.lms.dto.response.UserSummaryResponse;
import com.exponent.lms.service.UserService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/users")
@Slf4j
public class UserController {
	
	@Autowired
	private UserService userService;
	
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @Valid @RequestBody UserRegistrationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.registerUser(request));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getUserById(id));
    }
    
    @GetMapping
    public ResponseEntity<Page<UserSummaryResponse>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                userService.getAllUsers(page, size)
        );
    }
    
    @GetMapping("/internal/email/{email}")
    public ResponseEntity<UserAuthResponse> getUserByEmail(
            @PathVariable String email) {

        log.info("REST Request: Get user authentication details by email");

        UserAuthResponse response = userService.getUserByEmail(email);

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/admin/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> adminDashboard() {
        return ResponseEntity.ok("Welcome Admin");
    }
    
    @PostMapping("/assign-role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> assignRole(
            @Valid @RequestBody AssignRoleRequest request) {

        ApiResponse response = userService.assignRole(request);

        return ResponseEntity.ok(response);
    }
    
   // login - Customer - token
    // http://localhost:8004//api/v1/users/admin/dashboard - customer token ? 
    // login with admin - token
    // http://localhost:8004//api/v1/users/admin/dashboard - admin token ?


}
