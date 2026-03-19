package com.example.notificationservice.repository;

import com.example.notificationservice.entity.TourStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TourStatisticsRepository extends JpaRepository<TourStatistics, UUID> {

    @Query("SELECT COALESCE(SUM(t.totalBookings), 0) FROM TourStatistics t")
    Long sumTotalBookings();

    @Query("SELECT COALESCE(SUM(t.totalCancellations), 0) FROM TourStatistics t")
    Long sumTotalCancellations();

    @Query("SELECT COALESCE(SUM(t.totalLikes), 0) FROM TourStatistics t")
    Long sumTotalLikes();
}