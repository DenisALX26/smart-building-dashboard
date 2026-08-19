package com.energy.smartbuilding.controller;

import com.energy.smartbuilding.entity.EnergyConsumption;
import com.energy.smartbuilding.entity.Zone;
import com.energy.smartbuilding.service.EnergyManagementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/energy")
@CrossOrigin(origins = "http://localhost:4200")
public class EnergyController {

    private final EnergyManagementService energyManagementService;

    public EnergyController(EnergyManagementService energyManagementService) {
        this.energyManagementService = energyManagementService;
    }

    @GetMapping("/zones")
    public ResponseEntity<List<Zone>> getAllZones() {
        return ResponseEntity.ok(energyManagementService.getAllZones());
    }

    @PutMapping("/zones/{id}/toggle")
    public ResponseEntity<Zone> toggleZonePower(
            @PathVariable Long id,
            @RequestParam boolean powerState) {
        
        Zone updatedZone = energyManagementService.toggleZonePower(id, powerState);
        return ResponseEntity.ok(updatedZone);
    }

    @GetMapping("/zones/{id}/consumption")
    public ResponseEntity<List<EnergyConsumption>> getConsumption(@PathVariable Long id) {
        return ResponseEntity.ok(energyManagementService.getConsumptionForLast24Hours(id));
    }
}