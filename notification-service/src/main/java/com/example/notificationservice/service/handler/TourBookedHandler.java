package com.example.notificationservice.service.handler;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.entity.TourStatistics;
import com.example.notificationservice.enums.EventType;
import com.example.notificationservice.repository.TourStatisticsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class TourBookedHandler implements EventHandler {

    private final TourStatisticsRepository tourStatisticsRepository;

    @Override
    public EventType getEventType() {
        return EventType.TOUR_BOOKED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            UUID tourId = UUID.fromString(event.getEntityId());

            TourStatistics stats = tourStatisticsRepository.findById(tourId)
                    .orElseGet(() -> TourStatistics.builder().tourId(tourId).build());

            stats.setTotalBookings(stats.getTotalBookings() + 1);

            tourStatisticsRepository.save(stats);
            log.info("Incremented bookings for tour: {}", tourId);

        } catch (Exception e) {
            log.error("Failed to process TOUR_BOOKED event for entity {}", event.getEntityId(), e);
        }
    }
}