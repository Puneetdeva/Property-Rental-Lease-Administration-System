package com.property.backend.service;

import com.property.backend.entity.MaintenanceRequest;
import com.property.backend.entity.RentalUnit;
import com.property.backend.entity.Tenant;
import com.property.backend.repository.MaintenanceRequestRepository;
import com.property.backend.repository.RentalUnitRepository;
import com.property.backend.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@Service
public class MaintenanceRequestService {

    private static final Set<String> VALID_STATUSES = Set.of("Open", "Assigned", "In Progress", "Resolved");

    private final MaintenanceRequestRepository maintenanceRequestRepository;
    private final RentalUnitRepository rentalUnitRepository;
    private final TenantRepository tenantRepository;

    public MaintenanceRequestService(MaintenanceRequestRepository maintenanceRequestRepository,
                                     RentalUnitRepository rentalUnitRepository,
                                     TenantRepository tenantRepository) {
        this.maintenanceRequestRepository = maintenanceRequestRepository;
        this.rentalUnitRepository = rentalUnitRepository;
        this.tenantRepository = tenantRepository;
    }

    public List<MaintenanceRequest> getAllRequests() {
        return maintenanceRequestRepository.findAll();
    }

    public MaintenanceRequest getRequestById(Long id) {
        return maintenanceRequestRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Maintenance request not found with ID: " + id));
    }

    public MaintenanceRequest createRequest(MaintenanceRequest request) {
        Long unitId = request.getUnit().getUnitId();
        Long tenantId = request.getTenant().getTenantId();

        RentalUnit unit = rentalUnitRepository.findById(unitId)
                .orElseThrow(() -> new NoSuchElementException("Rental unit not found with ID: " + unitId));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new NoSuchElementException("Tenant not found with ID: " + tenantId));

        request.setUnit(unit);
        request.setTenant(tenant);
        if (request.getRequestDate() == null) {
            request.setRequestDate(LocalDateTime.now());
        }
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("Open");
        }
        validateStatus(request.getStatus());
        return maintenanceRequestRepository.save(request);
    }

    public MaintenanceRequest updateRequest(Long id, MaintenanceRequest updated) {
        MaintenanceRequest existing = getRequestById(id);
        validateStatus(updated.getStatus());

        if (updated.getUnit() != null && updated.getUnit().getUnitId() != null) {
            RentalUnit unit = rentalUnitRepository.findById(updated.getUnit().getUnitId())
                    .orElseThrow(() -> new NoSuchElementException("Rental unit not found"));
            existing.setUnit(unit);
        }
        if (updated.getTenant() != null && updated.getTenant().getTenantId() != null) {
            Tenant tenant = tenantRepository.findById(updated.getTenant().getTenantId())
                    .orElseThrow(() -> new NoSuchElementException("Tenant not found"));
            existing.setTenant(tenant);
        }

        existing.setIssueCategory(updated.getIssueCategory());
        existing.setDescription(updated.getDescription());
        existing.setPriority(updated.getPriority());
        existing.setStatus(updated.getStatus());
        existing.setResolutionNotes(updated.getResolutionNotes());
        return maintenanceRequestRepository.save(existing);
    }

    public void deleteRequest(Long id) {
        MaintenanceRequest existing = getRequestById(id);
        maintenanceRequestRepository.delete(existing);
    }

    private void validateStatus(String status) {
        if (!VALID_STATUSES.contains(status)) {
            throw new IllegalArgumentException("Invalid status. Allowed values: Open, Assigned, In Progress, Resolved.");
        }
    }
}