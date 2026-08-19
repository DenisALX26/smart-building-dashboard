package com.energy.smartbuilding.service;

import com.energy.smartbuilding.entity.EnergyConsumption;
import com.energy.smartbuilding.entity.Zone;
import com.energy.smartbuilding.repository.EnergyConsumptionRepository;
import com.energy.smartbuilding.repository.ZoneRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnergyManagementService {

    private final ZoneRepository zoneRepository;
    private final EnergyConsumptionRepository energyConsumptionRepository;

    public EnergyManagementService(ZoneRepository zoneRepository,
            EnergyConsumptionRepository energyConsumptionRepository) {
        this.zoneRepository = zoneRepository;
        this.energyConsumptionRepository = energyConsumptionRepository;
    }

    public List<Zone> getAllZones() {
        return zoneRepository.findAll();
    }

    @Transactional
    public Zone toggleZonePower(Long zoneId, boolean powerState) {
        Zone zone = zoneRepository.findById(zoneId)
                .orElseThrow(() -> new RuntimeException("Zona cu ID-ul " + zoneId + " nu a fost găsită!"));

        zone.setPoweredOn(powerState);
        return zoneRepository.save(zone);
    }

    public List<EnergyConsumption> getConsumptionForLast24Hours(Long zoneId) {
        LocalDateTime end = LocalDateTime.now();
        LocalDateTime start = end.minusDays(1);
        return energyConsumptionRepository.findByZoneIdAndTimestampBetween(zoneId, start, end);
    }
}