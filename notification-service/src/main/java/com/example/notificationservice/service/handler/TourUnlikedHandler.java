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
public class TourUnlikedHandler implements EventHandler{

    private final TourStatisticsRepository tourStatisticsRepository;

    @Override
    public EventType getEventType() {
        return EventType.TOUR_UNLIKED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            UUID tourId = UUID.fromString(event.getEntityId());

            TourStatistics stats = tourStatisticsRepository.findById(tourId)
                    .orElseGet(() -> TourStatistics.builder().tourId(tourId).build());

            if (stats.getTotalLikes() > 0) {
                stats.setTotalLikes(stats.getTotalLikes() - 1);
            } else {
                log.warn("Received UNLIKED event for tour {} but likes are already 0. Ignoring decrement.", tourId);
            }

            tourStatisticsRepository.save(stats);
            log.info("Processed TOUR_UNLIKED for tour: {}", tourId);

        } catch (Exception e) {
            log.error("Failed to process TOUR_UNLIKED event for entity {}", event.getEntityId(), e);
        }
    }
}
