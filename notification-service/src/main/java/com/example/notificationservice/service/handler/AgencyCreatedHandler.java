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
public class AgencyCreatedHandler implements EventHandler{

    private final UserStatisticsRepository userStatisticsRepository;
    private static final Long SINGLETON_ID = 1L;

    @Override
    public EventType getEventType() {
        return EventType.AGENCY_CREATED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            UserStatistics stats = userStatisticsRepository.findById(SINGLETON_ID)
                    .orElseGet(() -> UserStatistics.builder().id(SINGLETON_ID).build());

            stats.setTotalAgencies(stats.getTotalAgencies() + 1);

            userStatisticsRepository.save(stats);
            log.info("Incremented global agencies count. Total: {}", stats.getTotalAgencies());

        } catch (Exception e) {
            log.error("Failed to process AGENCY_CREATED event", e);
        }
    }
}
