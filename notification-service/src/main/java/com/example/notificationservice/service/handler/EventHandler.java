package com.example.notificationservice.service.handler;

import com.example.notificationservice.dto.SystemEvent;
import com.example.notificationservice.enums.EventType;

public interface EventHandler {
    EventType getEventType();
    void handle(SystemEvent event);
}