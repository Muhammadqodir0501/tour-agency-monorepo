package com.example.notificationservice.dto.response;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data
@Builder
public class AgencyStatsResponse {
    private UUID agencyId;
    private Long totalToursCreated;
    private Long totalToursDeleted;
}