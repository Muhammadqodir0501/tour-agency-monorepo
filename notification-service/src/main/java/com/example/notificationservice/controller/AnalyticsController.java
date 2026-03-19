package com.example.notificationservice.controller;

import com.example.notificationservice.dto.response.AgencyStatsResponse;
import com.example.notificationservice.dto.response.GlobalTourStatsResponse;
import com.example.notificationservice.dto.response.TourStatsResponse;
import com.example.notificationservice.dto.response.UserStatsResponse;
import com.example.notificationservice.entity.AgencyStatistics;
import com.example.notificationservice.entity.TourStatistics;
import com.example.notificationservice.entity.UserStatistics;
import com.example.notificationservice.repository.AgencyStatisticsRepository;
import com.example.notificationservice.repository.TourStatisticsRepository;
import com.example.notificationservice.repository.UserStatisticsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final UserStatisticsRepository userStatisticsRepository;
    private final AgencyStatisticsRepository agencyStatisticsRepository;
    private final TourStatisticsRepository tourStatisticsRepository;

    private static final Long SINGLETON_ID = 1L;

    @GetMapping("/users")
    public ResponseEntity<UserStatsResponse> getUserStatistics() {
        UserStatistics stats = userStatisticsRepository.findById(SINGLETON_ID)
                .orElseGet(() -> UserStatistics.builder()
                        .totalUsers(0L)
                        .totalAgencies(0L)
                        .build());

        return ResponseEntity.ok(UserStatsResponse.builder()
                .totalUsers(stats.getTotalUsers())
                .totalAgencies(stats.getTotalAgencies())
                .build());
    }

    @GetMapping("/agencies/{agencyId}")
    public ResponseEntity<AgencyStatsResponse> getAgencyStatistics(@PathVariable UUID agencyId) {
        AgencyStatistics stats = agencyStatisticsRepository.findById(agencyId)
                .orElseGet(() -> AgencyStatistics.builder()
                        .agencyId(agencyId)
                        .totalToursCreated(0L)
                        .totalToursDeleted(0L)
                        .build());

        return ResponseEntity.ok(AgencyStatsResponse.builder()
                .agencyId(stats.getAgencyId())
                .totalToursCreated(stats.getTotalToursCreated())
                .totalToursDeleted(stats.getTotalToursDeleted())
                .build());
    }

    @GetMapping("/tours/{tourId}")
    public ResponseEntity<TourStatsResponse> getTourStatistics(@PathVariable UUID tourId) {
        TourStatistics stats = tourStatisticsRepository.findById(tourId)
                .orElseGet(() -> TourStatistics.builder()
                        .tourId(tourId)
                        .totalBookings(0L)
                        .totalCancellations(0L)
                        .totalLikes(0L)
                        .build());

        return ResponseEntity.ok(TourStatsResponse.builder()
                .tourId(stats.getTourId())
                .totalBookings(stats.getTotalBookings())
                .totalCancellations(stats.getTotalCancellations())
                .totalLikes(stats.getTotalLikes())
                .build());
    }

    @GetMapping("/tours/global")
    public ResponseEntity<GlobalTourStatsResponse> getGlobalTourStatistics() {

        Long totalBookings = tourStatisticsRepository.sumTotalBookings();
        Long totalCancellations = tourStatisticsRepository.sumTotalCancellations();
        Long totalLikes = tourStatisticsRepository.sumTotalLikes();

        return ResponseEntity.ok(GlobalTourStatsResponse.builder()
                .totalGlobalBookings(totalBookings)
                .totalGlobalCancellations(totalCancellations)
                .totalGlobalLikes(totalLikes)
                .build());
    }
}