package com.example.notificationservice.service.handler;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.entity.AgencyStatistics; // Создай эту Entity сам
import com.example.notificationservice.enums.EventType;
import com.example.notificationservice.repository.AgencyStatisticsRepository; // И этот репозиторий
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class TourCreatedHandler implements EventHandler {

    private final AgencyStatisticsRepository agencyStatisticsRepository;
    private final ObjectMapper objectMapper;

    @Override
    public EventType getEventType() {
        return EventType.TOUR_CREATED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            Map<String, Object> payload = objectMapper.convertValue(event.getPayload(), Map.class);

            if (!payload.containsKey("agencyId")) {
                log.error("Critical: Payload missing 'agencyId' for event {}", event.getEntityId());
                return;
            }

            UUID agencyId = UUID.fromString(String.valueOf(payload.get("agencyId")));

            AgencyStatistics stats = agencyStatisticsRepository.findById(agencyId)
                    .orElseGet(() -> AgencyStatistics.builder().agencyId(agencyId).build());

            stats.setTotalToursCreated(stats.getTotalToursCreated() + 1);
            agencyStatisticsRepository.save(stats);

        } catch (Exception e) {
            log.error("Failed to process TOUR_CREATED event", e);
        }
    }
}