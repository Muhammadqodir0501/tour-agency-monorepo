package com.example.notificationservice.service;

import com.example.notificationservice.config.RabbitConfig;
import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.entity.AnalyticsEvent;
import com.example.notificationservice.repository.AnalyticsRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationListener {

    private final AnalyticsRepository analyticsRepository;
    private final StatisticsAggregationService aggregationService;
    private final ObjectMapper objectMapper;

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    @Transactional
    public void handleEvent(SystemEvent systemEvent) {
        try {
            AnalyticsEvent event = AnalyticsEvent.builder()
                    .eventType(systemEvent.getEventType())
                    .userId(systemEvent.getUserId())
                    .timestamp(systemEvent.getTimestamp())
                    .payload(objectMapper.writeValueAsString(systemEvent.getPayload()))
                    .entityId(systemEvent.getEntityId())
                    .build();
            analyticsRepository.save(event);

            aggregationService.process(systemEvent);

        } catch (Exception e) {
            log.error("Error processing event {}", systemEvent.getEventType(), e);
        }
    }
}