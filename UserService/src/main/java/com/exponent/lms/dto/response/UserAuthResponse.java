package com.exponent.lms.dto.response;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAuthResponse {

    private Long id;

    private String email;

    private String password;

    private Boolean active;

    private Boolean accountLocked;

    private Set<String> roles;
}
