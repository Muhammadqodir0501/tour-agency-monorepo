package com.example.notificationservice.repository;

import com.example.notificationservice.entity.AnalyticsEvent;
import com.example.notificationservice.enums.EventType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AnalyticsRepository extends JpaRepository<AnalyticsEvent, UUID> {

    @Query("SELECT COUNT(a) FROM AnalyticsEvent a WHERE a.eventType = :eventType AND a.timestamp BETWEEN :startDate AND :endDate")
    long countEventsByTypeAndDate(
            @Param("eventType") EventType eventType,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    List<AnalyticsEvent> findAllByEntityIdOrderByTimestampDesc(String entityId);

    @Query("SELECT a FROM AnalyticsEvent a WHERE a.eventType = :eventType AND a.timestamp BETWEEN :startDate AND :endDate")
    List<AnalyticsEvent> getEventsDataByTypeAndDate(@Param("eventType") EventType eventType,
                                                    @Param("startDate") LocalDateTime startDate,
                                                    @Param("endDate") LocalDateTime endDate
    );

}