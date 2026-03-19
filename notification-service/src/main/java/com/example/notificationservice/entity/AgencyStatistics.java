package com.example.notificationservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Entity
@Table(name = "agency_statistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgencyStatistics {

    @Id
    @Column(name = "agency_id", updatable = false, nullable = false)
    private UUID agencyId;

    @Column(name = "total_tours_created", nullable = false)
    @Builder.Default
    private Long totalToursCreated = 0L;

    @Column(name = "total_tours_deleted", nullable = false)
    @Builder.Default
    private Long totalToursDeleted = 0L;
}