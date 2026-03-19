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
public class TourLikedHandler implements EventHandler {

    private final TourStatisticsRepository tourStatisticsRepository;

    @Override
    public EventType getEventType() {
        return EventType.TOUR_LIKED;
    }

    @Override
    public void handle(SystemEvent event) {
        try{
            UUID tourId = UUID.fromString(event.getEntityId());

            TourStatistics stats = tourStatisticsRepository.findById(tourId)
                    .orElseGet(() -> TourStatistics.builder().tourId(tourId).build());

            stats.setTotalLikes(stats.getTotalLikes() + 1);

            tourStatisticsRepository.save(stats);

        }catch (Exception e){
            log.error("Failed to process TOUR_LIKED event", e);
        }
    }


}
