package com.property.backend.repository;

import com.property.backend.entity.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {
    List<MaintenanceRequest> findByStatus(String status);
    boolean existsByUnit_UnitId(Long unitId);
    boolean existsByTenant_TenantId(Long tenantId);
}