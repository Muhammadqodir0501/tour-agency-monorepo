package com.example.notificationservice.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GlobalTourStatsResponse {
    private Long totalGlobalBookings;
    private Long totalGlobalCancellations;
    private Long totalGlobalLikes;
}