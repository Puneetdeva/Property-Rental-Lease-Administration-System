package com.property.backend.service;

import com.property.backend.entity.Property;
import com.property.backend.entity.RentalUnit;
import com.property.backend.repository.LeaseRepository;
import com.property.backend.repository.MaintenanceRequestRepository;
import com.property.backend.repository.PropertyRepository;
import com.property.backend.repository.RentalUnitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class RentalUnitService {

    private final RentalUnitRepository rentalUnitRepository;
    private final PropertyRepository propertyRepository;
    private final LeaseRepository leaseRepository;
    private final MaintenanceRequestRepository maintenanceRequestRepository;

    public RentalUnitService(RentalUnitRepository rentalUnitRepository,
                             PropertyRepository propertyRepository,
                             LeaseRepository leaseRepository,
                             MaintenanceRequestRepository maintenanceRequestRepository) {
        this.rentalUnitRepository = rentalUnitRepository;
        this.propertyRepository = propertyRepository;
        this.leaseRepository = leaseRepository;
        this.maintenanceRequestRepository = maintenanceRequestRepository;
    }

    public List<RentalUnit> getAllUnits() {
        return rentalUnitRepository.findAll();
    }

    public RentalUnit getUnitById(Long id) {
        return rentalUnitRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Rental unit not found with ID: " + id));
    }

    public RentalUnit createUnit(RentalUnit unit) {
        Long propId = unit.getProperty().getPropertyId();
        Property property = propertyRepository.findById(propId)
                .orElseThrow(() -> new NoSuchElementException("Property not found with ID: " + propId));
        unit.setProperty(property);
        if (unit.getUnitStatus() == null || unit.getUnitStatus().isBlank()) {
            unit.setUnitStatus("Vacant");
        }
        return rentalUnitRepository.save(unit);
    }

    public RentalUnit updateUnit(Long id, RentalUnit updated) {
        RentalUnit existing = getUnitById(id);
        Long propId = updated.getProperty().getPropertyId();
        Property property = propertyRepository.findById(propId)
                .orElseThrow(() -> new NoSuchElementException("Property not found with ID: " + propId));

        existing.setProperty(property);
        existing.setUnitNumber(updated.getUnitNumber());
        existing.setFloor(updated.getFloor());
        existing.setBedrooms(updated.getBedrooms());
        existing.setMonthlyRent(updated.getMonthlyRent());
        existing.setUnitStatus(updated.getUnitStatus());
        return rentalUnitRepository.save(existing);
    }

    public void deleteUnit(Long id) {
        RentalUnit existing = getUnitById(id);
        if (leaseRepository.existsByUnit_UnitId(id)) {
            throw new IllegalArgumentException("Cannot hard-delete rental unit with lease history.");
        }
        if (maintenanceRequestRepository.existsByUnit_UnitId(id)) {
            throw new IllegalArgumentException("Cannot delete rental unit with maintenance request history.");
        }
        rentalUnitRepository.delete(existing);
    }
}