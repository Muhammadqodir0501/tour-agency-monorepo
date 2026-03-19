package com.example.notificationservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "tour_statistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TourStatistics {

    @Id
    @Column(name = "tour_id", updatable = false, nullable = false)
    private UUID tourId;

    @Column(name = "total_bookings", nullable = false)
    @Builder.Default
    private Long totalBookings = 0L;

    @Column(name = "total_cancellations", nullable = false)
    @Builder.Default
    private Long totalCancellations = 0L;

    @Column(name = "total_likes", nullable = false)
    @Builder.Default
    private Long totalLikes = 0L;
}