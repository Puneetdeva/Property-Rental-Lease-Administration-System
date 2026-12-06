package com.property.backend.repository;

import com.property.backend.entity.Lease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeaseRepository extends JpaRepository<Lease, Long> {

    boolean existsByUnit_UnitId(Long unitId);

    boolean existsByTenant_TenantId(Long tenantId);

    // Check for overlapping active leases on the same unit (used when creating a new lease)
    @Query("SELECT COUNT(l) > 0 FROM Lease l WHERE l.unit.unitId = :unitId " +
           "AND l.leaseStatus = 'Active' " +
           "AND l.startDate <= :endDate AND l.endDate >= :startDate")
    boolean existsOverlappingActiveLease(@Param("unitId") Long unitId,
                                         @Param("startDate") LocalDate startDate,
                                         @Param("endDate") LocalDate endDate);

    // Same overlap check excluding the current lease ID (used when updating/renewing a lease)
    @Query("SELECT COUNT(l) > 0 FROM Lease l WHERE l.unit.unitId = :unitId " +
           "AND l.leaseId <> :leaseId " +
           "AND l.leaseStatus = 'Active' " +
           "AND l.startDate <= :endDate AND l.endDate >= :startDate")
    boolean existsOverlappingActiveLeaseExcludingId(@Param("unitId") Long unitId,
                                                    @Param("leaseId") Long leaseId,
                                                    @Param("startDate") LocalDate startDate,
                                                    @Param("endDate") LocalDate endDate);

    // Find active leases expiring on or before a target date (for the Dashboard)
    List<Lease> findByLeaseStatusAndEndDateLessThanEqual(String leaseStatus, LocalDate targetDate);
}