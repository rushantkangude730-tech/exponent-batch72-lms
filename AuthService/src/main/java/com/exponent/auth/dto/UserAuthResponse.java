package com.exponent.auth.dto;

import java.util.Set;

import lombok.Data;

@Data
public class UserAuthResponse {

    private Long id;

    private String email;

    private String password;

    private Boolean active;

    private Boolean accountLocked;

    private Set<String> roles;
}
