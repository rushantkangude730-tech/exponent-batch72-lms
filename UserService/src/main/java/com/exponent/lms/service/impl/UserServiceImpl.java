package com.exponent.lms.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exponent.lms.dto.request.ChangePasswordRequest;
import com.exponent.lms.dto.request.LoginRequest;
import com.exponent.lms.dto.request.UpdateUserRequest;
import com.exponent.lms.dto.request.UserRegistrationRequest;
import com.exponent.lms.dto.response.ApiResponse;
import com.exponent.lms.dto.response.LoginResponse;
import com.exponent.lms.dto.response.UserResponse;
import com.exponent.lms.entity.Address;
import com.exponent.lms.entity.Branch;
import com.exponent.lms.entity.Role;
import com.exponent.lms.entity.User;
import com.exponent.lms.exception.BadRequestException;
import com.exponent.lms.exception.DuplicateResourceException;
import com.exponent.lms.exception.ResourceNotFoundException;
import com.exponent.lms.mapper.UserMapper;
import com.exponent.lms.repo.AddressRepository;
import com.exponent.lms.repo.BranchRepository;
import com.exponent.lms.repo.RoleRepository;
import com.exponent.lms.repo.UserRepository;
import com.exponent.lms.service.UserService;
import com.exponent.lms.utils.AppConstants;
import com.exponent.lms.utils.CustomerCodeGenerator;
import com.exponent.lms.enums.RoleType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BranchRepository branchRepository;
    private final AddressRepository addressRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final CustomerCodeGenerator customerCodeGenerator;
    
    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {

        LOGGER.info("Registering new user with email : {}", request.getEmail());

        // Validation
        if (!request.getPassword().equals(request.getConfirmPassword())) {

            throw new BadRequestException(
                    "Password and Confirm Password do not match.");

        }

        // Duplicate Check
        if (userRepository.existsByEmail(request.getEmail())) {

            throw new DuplicateResourceException(
                    "Email already exists.");

        }

        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {

            throw new DuplicateResourceException(
                    "Mobile number already exists.");

        }

        if (userRepository.existsByPanNumber(request.getPanNumber())) {

            throw new DuplicateResourceException(
                    "PAN already exists.");

        }

        if (userRepository.existsByAadhaarNumber(request.getAadhaarNumber())) {

            throw new DuplicateResourceException(
                    "Aadhaar already exists.");

        }

        // Fetch Branch
        Branch branch = branchRepository.findById(request.getBranchId())

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                AppConstants.BRANCH_NOT_FOUND));

        // Fetch Role
        Role role = roleRepository

                .findByRoleName(RoleType.CUSTOMER)

                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                AppConstants.ROLE_NOT_FOUND));

        // Map DTO -> Entity
        User user = userMapper.toEntity(request);
        
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setBranch(branch);

        user.setActive(true);

        user.setAccountLocked(false);

        user.setFailedLoginAttempts(0);

        user.setLastLogin(null);

        user.setCreatedAt(LocalDateTime.now());

        user.setUpdatedAt(LocalDateTime.now());

        user.getRoles().add(role);
        
        Address address = Address.builder()
                .addressLine1(request.getAddressLine1())
                .addressLine2(request.getAddressLine2())
                .landmark(request.getLandmark())
                .city(request.getCity())
                .state(request.getState())
                .country(request.getCountry())
                .pinCode(request.getPinCode())
                .build();

        user.setAddress(address);
        
        user = userRepository.save(user);

        // Encrypt Password

        // Save User

        // Generate Customer Code  101
        
        String customerCode =

                customerCodeGenerator.generateCustomerCode(user.getId());

        user.setCustomerCode(customerCode);

       
        

        // Save Again
        user = userRepository.save(user);

        // Return Response
        
        return userMapper.toResponse(user);

    }

	@Override
	public LoginResponse login(LoginRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserResponse getUserById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserResponse> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserResponse updateUser(Long id, UpdateUserRequest request) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse deleteUser(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse changePassword(Long id, ChangePasswordRequest request) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
