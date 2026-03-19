package com.example.notificationservice.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserStatsResponse {
    private Long totalUsers;
    private Long totalAgencies;
}