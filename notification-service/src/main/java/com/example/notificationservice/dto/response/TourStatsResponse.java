package com.example.notificationservice.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data
@Builder
public class TourStatsResponse {
    private UUID tourId;
    private Long totalBookings;
    private Long totalCancellations;
    private Long totalLikes;
}