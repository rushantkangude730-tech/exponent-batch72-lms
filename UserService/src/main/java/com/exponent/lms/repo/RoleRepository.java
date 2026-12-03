package com.exponent.lms.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exponent.lms.entity.Role;
import com.exponent.lms.enums.RoleType;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    boolean existsByRoleName(RoleType roleName);

    Optional<Role> findByRoleName(RoleType roleName);

}