package com.exponent.lms.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exponent.lms.entity.Permission;
import com.exponent.lms.enums.PermissionType;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {

    boolean existsByPermissionName(PermissionType permissionName);

    Optional<Permission> findByPermissionName(PermissionType permissionName);

}