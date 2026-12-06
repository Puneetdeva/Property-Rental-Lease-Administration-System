package com.property.backend.service;

import com.property.backend.entity.Tenant;
import com.property.backend.repository.LeaseRepository;
import com.property.backend.repository.MaintenanceRequestRepository;
import com.property.backend.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TenantService {

    private final TenantRepository tenantRepository;
    private final LeaseRepository leaseRepository;
    private final MaintenanceRequestRepository maintenanceRequestRepository;

    public TenantService(TenantRepository tenantRepository,
                         LeaseRepository leaseRepository,
                         MaintenanceRequestRepository maintenanceRequestRepository) {
        this.tenantRepository = tenantRepository;
        this.leaseRepository = leaseRepository;
        this.maintenanceRequestRepository = maintenanceRequestRepository;
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Tenant getTenantById(Long id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Tenant not found with ID: " + id));
    }

    public Tenant createTenant(Tenant tenant) {
        if (tenantRepository.existsByTenantCode(tenant.getTenantCode())) {
            throw new IllegalArgumentException("Tenant code already exists: " + tenant.getTenantCode());
        }
        if (tenantRepository.existsByEmail(tenant.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + tenant.getEmail());
        }
        return tenantRepository.save(tenant);
    }

    public Tenant updateTenant(Long id, Tenant updated) {
        Tenant existing = getTenantById(id);
        existing.setTenantCode(updated.getTenantCode());
        existing.setFullName(updated.getFullName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
        existing.setCurrentAddress(updated.getCurrentAddress());
        return tenantRepository.save(existing);
    }

    public void deleteTenant(Long id) {
        Tenant existing = getTenantById(id);
        if (leaseRepository.existsByTenant_TenantId(id)) {
            throw new IllegalArgumentException("Cannot hard-delete tenant with existing or past lease history.");
        }
        if (maintenanceRequestRepository.existsByTenant_TenantId(id)) {
            throw new IllegalArgumentException("Cannot delete tenant with maintenance request history.");
        }
        tenantRepository.delete(existing);
    }
}