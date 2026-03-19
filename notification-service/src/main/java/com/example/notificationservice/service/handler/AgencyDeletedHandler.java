package com.example.notificationservice.service.handler;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.entity.UserStatistics;
import com.example.notificationservice.enums.EventType;
import com.example.notificationservice.repository.UserStatisticsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
@Slf4j
public class AgencyDeletedHandler implements EventHandler {

    private final UserStatisticsRepository userStatisticsRepository;
    private static final Long SINGLETON_ID = 1L;

    @Override
    public EventType getEventType() {
        return EventType.AGENCY_DELETED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            UserStatistics stats = userStatisticsRepository.findById(SINGLETON_ID)
                    .orElseGet(() -> UserStatistics.builder().id(SINGLETON_ID).build());

            if (stats.getTotalAgencies() > 0) {
                stats.setTotalAgencies(stats.getTotalAgencies() - 1);
            } else {
                log.warn("Received AGENCY_DELETED but totalAgencies is 0. Ignoring decrement.");
            }

            userStatisticsRepository.save(stats);
            log.info("Decremented global agencies count. Total: {}", stats.getTotalAgencies());

        } catch (Exception e) {
            log.error("Failed to process AGENCY_DELETED event", e);
        }
    }
}
