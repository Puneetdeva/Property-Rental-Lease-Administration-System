package com.property.backend.service;

import com.property.backend.entity.Property;
import com.property.backend.repository.PropertyRepository;
import com.property.backend.repository.RentalUnitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final RentalUnitRepository rentalUnitRepository;

    public PropertyService(PropertyRepository propertyRepository, RentalUnitRepository rentalUnitRepository) {
        this.propertyRepository = propertyRepository;
        this.rentalUnitRepository = rentalUnitRepository;
    }

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public Property getPropertyById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Property not found with ID: " + id));
    }

    public Property createProperty(Property property) {
        if (propertyRepository.existsByPropertyCode(property.getPropertyCode())) {
            throw new IllegalArgumentException("Property code already exists: " + property.getPropertyCode());
        }
        return propertyRepository.save(property);
    }

    public Property updateProperty(Long id, Property updated) {
        Property existing = getPropertyById(id);
        existing.setPropertyCode(updated.getPropertyCode());
        existing.setPropertyName(updated.getPropertyName());
        existing.setPropertyType(updated.getPropertyType());
        existing.setAddress(updated.getAddress());
        existing.setCity(updated.getCity());
        existing.setManagerName(updated.getManagerName());
        existing.setActive(updated.getActive());
        return propertyRepository.save(existing);
    }

    public void deleteProperty(Long id) {
        Property existing = getPropertyById(id);
        if (rentalUnitRepository.existsByProperty_PropertyId(id)) {
            throw new IllegalArgumentException("Cannot delete property with existing rental units. Deactivate it instead.");
        }
        propertyRepository.delete(existing);
    }
}