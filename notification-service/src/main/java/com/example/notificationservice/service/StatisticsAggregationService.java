package com.example.notificationservice.service;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.enums.EventType;
import com.example.notificationservice.service.handler.EventHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Slf4j
public class StatisticsAggregationService {

    private final Map<EventType, EventHandler> handlers;

    public StatisticsAggregationService(List<EventHandler> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(EventHandler::getEventType, Function.identity()));
    }

    public void process(SystemEvent event) {
        EventHandler handler = handlers.get(event.getEventType());
        if (handler == null) {
            log.warn("No handler found for event type: {}", event.getEventType());
            return;
        }
        handler.handle(event);
    }
}