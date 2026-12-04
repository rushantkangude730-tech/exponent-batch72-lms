package com.exponent.auth.service;

import com.exponent.auth.dto.LoginRequest;
import com.exponent.auth.dto.LoginResponse;

public interface AuthService {
	
	 LoginResponse login(LoginRequest request);

}
