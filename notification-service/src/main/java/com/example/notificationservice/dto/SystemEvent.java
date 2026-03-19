package com.example.notificationservice.dto;

import com.example.notificationservice.enums.EventType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class SystemEvent {

    private EventType eventType;
    private String entityId;
    private UUID userId;
    private LocalDateTime timestamp;
    private Object payload;

}
