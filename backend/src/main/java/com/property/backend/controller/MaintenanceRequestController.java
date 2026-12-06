package com.property.backend.controller;

import com.property.backend.entity.MaintenanceRequest;
import com.property.backend.service.MaintenanceRequestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance-requests")
@CrossOrigin(origins = "http://localhost:4200")
public class MaintenanceRequestController {

    private final MaintenanceRequestService maintenanceRequestService;

    public MaintenanceRequestController(MaintenanceRequestService maintenanceRequestService) {
        this.maintenanceRequestService = maintenanceRequestService;
    }

    @GetMapping
    public List<MaintenanceRequest> getAllRequests() {
        return maintenanceRequestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public MaintenanceRequest getRequestById(@PathVariable Long id) {
        return maintenanceRequestService.getRequestById(id);
    }

    @PostMapping
    public ResponseEntity<MaintenanceRequest> createRequest(@Valid @RequestBody MaintenanceRequest request) {
        return new ResponseEntity<>(maintenanceRequestService.createRequest(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public MaintenanceRequest updateRequest(@PathVariable Long id, @Valid @RequestBody MaintenanceRequest request) {
        return maintenanceRequestService.updateRequest(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        maintenanceRequestService.deleteRequest(id);
        return ResponseEntity.noContent().build();
    }
}