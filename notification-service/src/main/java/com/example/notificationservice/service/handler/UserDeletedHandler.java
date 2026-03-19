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
public class UserDeletedHandler implements EventHandler {

    private final UserStatisticsRepository userStatisticsRepository;
    private static final Long SINGLETON_ID = 1L;

    @Override
    public EventType getEventType() {
        return EventType.USER_DELETED;
    }

    @Override
    public void handle(SystemEvent event) {
        try {
            UserStatistics stats = userStatisticsRepository.findById(SINGLETON_ID)
                    .orElseGet(() -> UserStatistics.builder().id(SINGLETON_ID).build());

            if (stats.getTotalUsers() > 0) {
                stats.setTotalUsers(stats.getTotalUsers() - 1);
            } else {
                log.warn("Received USER_DELETED but totalUsers is 0. Ignoring decrement.");
            }

            userStatisticsRepository.save(stats);
            log.info("Decremented global users count. Total: {}", stats.getTotalUsers());

        } catch (Exception e) {
            log.error("Failed to process USER_DELETED event", e);
        }
    }
}
