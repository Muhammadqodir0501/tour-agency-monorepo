package com.example.notificationservice.service.handler;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.entity.AgencyStatistics;
import com.example.notificationservice.enums.EventType;
import com.example.notificationservice.repository.AgencyStatisticsRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class TourDeletedHandler implements EventHandler {

    private final AgencyStatisticsRepository agencyStatisticsRepository;
    private final ObjectMapper objectMapper;

    @Override
    public EventType getEventType() {
        return EventType.TOUR_DELETED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            Map<String, Object> payload = objectMapper.convertValue(event.getPayload(), Map.class);

            if (!payload.containsKey("agencyId")) {
                log.error("Critical: Payload missing 'agencyId' for event {}", event.getEntityId());
                return;
            }

            String agencyId = String.valueOf(payload.get("agencyId"));

            AgencyStatistics stats = agencyStatisticsRepository.findByAgencyId(agencyId)
                    .orElseGet(() -> AgencyStatistics.builder().agencyId(UUID.fromString(agencyId)).build());

            if (stats.getTotalToursCreated() > 0) {
                stats.setTotalToursCreated(stats.getTotalToursCreated() - 1);
            }

            stats.setTotalToursDeleted(stats.getTotalToursDeleted() + 1);

            agencyStatisticsRepository.save(stats);
            log.info("Decremented tours for agency: {}", agencyId);

        } catch (Exception e) {
            log.error("Failed to process TOUR_DELETED event", e);
        }
    }
}