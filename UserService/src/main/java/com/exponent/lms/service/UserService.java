package com.exponent.lms.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.exponent.lms.dto.request.AssignRoleRequest;
import com.exponent.lms.dto.request.ChangePasswordRequest;
import com.exponent.lms.dto.request.LoginRequest;
import com.exponent.lms.dto.request.UpdateUserRequest;
import com.exponent.lms.dto.request.UserRegistrationRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.LoginResponse;
import com.exponent.lms.dto.response.UserAuthResponse;
import com.exponent.lms.dto.response.UserResponse;
import com.exponent.lms.dto.response.UserSummaryResponse;

public interface UserService {
	
	    UserResponse registerUser(UserRegistrationRequest request);

	    LoginResponse login(LoginRequest request);

	    UserResponse getUserById(Long id);

	    Page<UserSummaryResponse> getAllUsers(int page, int size);

	    UserResponse updateUser(Long id, UpdateUserRequest request);

	    ApiResponse deleteUser(Long id);

	    ApiResponse changePassword(Long id, ChangePasswordRequest request);
	    
	    UserAuthResponse getUserByEmail(String email);
	    
	    ApiResponse assignRole(AssignRoleRequest request);


}
