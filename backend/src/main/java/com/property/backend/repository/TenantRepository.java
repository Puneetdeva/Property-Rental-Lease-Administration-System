package com.property.backend.repository;

import com.property.backend.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {
    boolean existsByTenantCode(String tenantCode);
    boolean existsByEmail(String email);
}