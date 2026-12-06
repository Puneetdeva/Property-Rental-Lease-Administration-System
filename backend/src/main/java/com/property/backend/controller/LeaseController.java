package com.property.backend.controller;

import com.property.backend.entity.Lease;
import com.property.backend.service.LeaseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leases")
@CrossOrigin(origins = "http://localhost:4200")
public class LeaseController {

    private final LeaseService leaseService;

    public LeaseController(LeaseService leaseService) {
        this.leaseService = leaseService;
    }

    @GetMapping
    public List<Lease> getAllLeases() {
        return leaseService.getAllLeases();
    }

    @GetMapping("/{id}")
    public Lease getLeaseById(@PathVariable Long id) {
        return leaseService.getLeaseById(id);
    }

    @GetMapping("/expiring")
    public List<Lease> getExpiringLeases(@RequestParam(defaultValue = "30") int days) {
        return leaseService.getExpiringLeases(days);
    }

    @PostMapping
    public ResponseEntity<Lease> createLease(@Valid @RequestBody Lease lease) {
        return new ResponseEntity<>(leaseService.createLease(lease), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public Lease updateLease(@PathVariable Long id, @Valid @RequestBody Lease lease) {
        return leaseService.updateLease(id, lease);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLease(@PathVariable Long id) {
        leaseService.deleteLease(id);
        return ResponseEntity.noContent().build();
    }
}