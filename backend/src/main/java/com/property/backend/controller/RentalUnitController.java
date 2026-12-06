package com.property.backend.controller;

import com.property.backend.entity.RentalUnit;
import com.property.backend.service.RentalUnitService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/units")
@CrossOrigin(origins = "http://localhost:4200")
public class RentalUnitController {

    private final RentalUnitService rentalUnitService;

    public RentalUnitController(RentalUnitService rentalUnitService) {
        this.rentalUnitService = rentalUnitService;
    }

    @GetMapping
    public List<RentalUnit> getAllUnits() {
        return rentalUnitService.getAllUnits();
    }

    @GetMapping("/{id}")
    public RentalUnit getUnitById(@PathVariable Long id) {
        return rentalUnitService.getUnitById(id);
    }

    @PostMapping
    public ResponseEntity<RentalUnit> createUnit(@Valid @RequestBody RentalUnit unit) {
        return new ResponseEntity<>(rentalUnitService.createUnit(unit), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public RentalUnit updateUnit(@PathVariable Long id, @Valid @RequestBody RentalUnit unit) {
        return rentalUnitService.updateUnit(id, unit);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUnit(@PathVariable Long id) {
        rentalUnitService.deleteUnit(id);
        return ResponseEntity.noContent().build();
    }
}