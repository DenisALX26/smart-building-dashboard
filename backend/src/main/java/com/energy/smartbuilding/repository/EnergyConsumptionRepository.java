package com.energy.smartbuilding.repository;

import com.energy.smartbuilding.entity.EnergyConsumption;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EnergyConsumptionRepository extends JpaRepository<EnergyConsumption, Long> {
    List<EnergyConsumption> findByZoneIdAndTimestampBetween(Long zoneId, LocalDateTime start, LocalDateTime end);
}