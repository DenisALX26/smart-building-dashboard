package com.energy.smartbuilding.service;

import com.energy.smartbuilding.entity.EnergyConsumption;
import com.energy.smartbuilding.entity.Zone;
import com.energy.smartbuilding.repository.EnergyConsumptionRepository;
import com.energy.smartbuilding.repository.ZoneRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class DataSimulationService {

    private final ZoneRepository zoneRepository;
    private final EnergyConsumptionRepository energyConsumptionRepository;
    private final Random random = new Random();

    public DataSimulationService(ZoneRepository zoneRepository, EnergyConsumptionRepository energyConsumptionRepository) {
        this.zoneRepository = zoneRepository;
        this.energyConsumptionRepository = energyConsumptionRepository;
    }

    @PostConstruct
    public void initData() {
        if (zoneRepository.count() == 0) {
            zoneRepository.save(new Zone("Etajul 1 - Open Space", "LIGHTING"));
            zoneRepository.save(new Zone("Etajul 1 - Server Room", "HVAC"));
            zoneRepository.save(new Zone("Etajul 2 - Sala de ședințe", "LIGHTING"));
            zoneRepository.save(new Zone("Etajul 2 - Birouri HR", "HVAC"));
            System.out.println("Zonele inițiale au fost adăugate cu succes!");
        }
    }

    @Scheduled(fixedRate = 60000)
    public void generateSimulatedData() {
        List<Zone> zones = zoneRepository.findAll();

        for (Zone zone : zones) {
            double consumption = 0.0;

            if (zone.isPoweredOn()) {
                consumption = 1.0 + (4.0 * random.nextDouble());
            }

            EnergyConsumption record = new EnergyConsumption(zone, LocalDateTime.now(), consumption);
            energyConsumptionRepository.save(record);
        }
        
        System.out.println("Am generat date noi de consum la " + LocalDateTime.now());
    }
}