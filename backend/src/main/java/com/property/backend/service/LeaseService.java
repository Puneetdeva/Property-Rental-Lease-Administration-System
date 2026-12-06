package com.property.backend.service;

import com.property.backend.entity.Lease;
import com.property.backend.entity.RentalUnit;
import com.property.backend.entity.Tenant;
import com.property.backend.repository.LeaseRepository;
import com.property.backend.repository.RentalUnitRepository;
import com.property.backend.repository.TenantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final RentalUnitRepository rentalUnitRepository;
    private final TenantRepository tenantRepository;

    public LeaseService(LeaseRepository leaseRepository,
                        RentalUnitRepository rentalUnitRepository,
                        TenantRepository tenantRepository) {
        this.leaseRepository = leaseRepository;
        this.rentalUnitRepository = rentalUnitRepository;
        this.tenantRepository = tenantRepository;
    }

    public List<Lease> getAllLeases() {
        return leaseRepository.findAll();
    }

    public Lease getLeaseById(Long id) {
        return leaseRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Lease not found with ID: " + id));
    }

    public List<Lease> getExpiringLeases(int days) {
        LocalDate targetDate = LocalDate.now().plusDays(days);
        return leaseRepository.findByLeaseStatusAndEndDateLessThanEqual("Active", targetDate);
    }

    @Transactional
    public Lease createLease(Lease lease) {
        if (lease.getEndDate().isBefore(lease.getStartDate())) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }

        Long unitId = lease.getUnit().getUnitId();
        Long tenantId = lease.getTenant().getTenantId();

        RentalUnit unit = rentalUnitRepository.findById(unitId)
                .orElseThrow(() -> new NoSuchElementException("Rental unit not found with ID: " + unitId));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new NoSuchElementException("Tenant not found with ID: " + tenantId));

        String status = (lease.getLeaseStatus() == null || lease.getLeaseStatus().isBlank())
                ? "Active" : lease.getLeaseStatus();

        if ("Active".equalsIgnoreCase(status)) {
            boolean overlaps = leaseRepository.existsOverlappingActiveLease(
                    unitId, lease.getStartDate(), lease.getEndDate());
            if (overlaps) {
                throw new IllegalArgumentException("Unit already has an overlapping active lease for these dates.");
            }
            unit.setUnitStatus("Occupied");
            rentalUnitRepository.save(unit);
        }

        lease.setUnit(unit);
        lease.setTenant(tenant);
        lease.setLeaseStatus(status);
        return leaseRepository.save(lease);
    }

    @Transactional
    public Lease updateLease(Long id, Lease updated) {
        Lease existing = getLeaseById(id);

        if (updated.getEndDate().isBefore(updated.getStartDate())) {
            throw new IllegalArgumentException("End date cannot be before start date.");
        }

        Long unitId = updated.getUnit().getUnitId();
        Long tenantId = updated.getTenant().getTenantId();

        RentalUnit unit = rentalUnitRepository.findById(unitId)
                .orElseThrow(() -> new NoSuchElementException("Rental unit not found with ID: " + unitId));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new NoSuchElementException("Tenant not found with ID: " + tenantId));

        String newStatus = updated.getLeaseStatus();

        if ("Active".equalsIgnoreCase(newStatus)) {
            boolean overlaps = leaseRepository.existsOverlappingActiveLeaseExcludingId(
                    unitId, id, updated.getStartDate(), updated.getEndDate());
            if (overlaps) {
                throw new IllegalArgumentException("Unit already has an overlapping active lease for these dates.");
            }
            unit.setUnitStatus("Occupied");
            rentalUnitRepository.save(unit);
        } else if ("Expired".equalsIgnoreCase(newStatus) || "Terminated".equalsIgnoreCase(newStatus) || "Cancelled".equalsIgnoreCase(newStatus)) {
            unit.setUnitStatus("Vacant");
            rentalUnitRepository.save(unit);
        }

        existing.setLeaseNumber(updated.getLeaseNumber());
        existing.setUnit(unit);
        existing.setTenant(tenant);
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setMonthlyRent(updated.getMonthlyRent());
        existing.setDepositAmount(updated.getDepositAmount());
        existing.setLeaseStatus(newStatus);
        return leaseRepository.save(existing);
    }

    @Transactional
    public void deleteLease(Long id) {
        Lease existing = getLeaseById(id);
        RentalUnit unit = existing.getUnit();
        if ("Active".equalsIgnoreCase(existing.getLeaseStatus())) {
            unit.setUnitStatus("Vacant");
            rentalUnitRepository.save(unit);
        }
        leaseRepository.delete(existing);
    }
}