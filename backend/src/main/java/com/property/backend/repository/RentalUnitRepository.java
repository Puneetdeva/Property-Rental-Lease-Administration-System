package com.property.backend.repository;

import com.property.backend.entity.RentalUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RentalUnitRepository extends JpaRepository<RentalUnit, Long> {
    List<RentalUnit> findByProperty_PropertyId(Long propertyId);
    boolean existsByProperty_PropertyId(Long propertyId);
}