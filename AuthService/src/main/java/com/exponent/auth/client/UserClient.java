package com.exponent.auth.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.exponent.auth.config.FeignClientConfig;
import com.exponent.auth.dto.UserAuthResponse;

@FeignClient(name = "USERSERVICE", url = "http://localhost:8001", configuration = FeignClientConfig.class)
public interface UserClient {

	@GetMapping("/api/v1/users/internal/email/{email}")
	UserAuthResponse getUserByEmail(@PathVariable("email") String email);

}
