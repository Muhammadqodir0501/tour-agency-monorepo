package com.example.notificationservice.repository;

import com.example.notificationservice.entity.AgencyStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AgencyStatisticsRepository extends JpaRepository<AgencyStatistics, UUID> {
    Optional<AgencyStatistics> findByAgencyId(String agencyId);
}