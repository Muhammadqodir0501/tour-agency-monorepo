package org.example.touragency.repository;

import org.example.touragency.model.entity.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RatingRepository extends JpaRepository<Rating, UUID> {

    Optional<Rating> findByUserIdAndTourId(UUID userId, UUID tourId);

    void deleteByTourId(UUID tourId);

    void deleteByUserId(UUID userId);


}