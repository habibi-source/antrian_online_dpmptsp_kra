package com.nun.ringkes.repository;

import com.nun.ringkes.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
    boolean existsByAntrian_Id(Long antrianId);
}
