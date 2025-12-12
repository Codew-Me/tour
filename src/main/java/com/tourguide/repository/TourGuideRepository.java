package com.tourguide.repository;

import com.tourguide.model.TourGuide;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TourGuideRepository extends JpaRepository<TourGuide, Long> {
    List<TourGuide> findByStatus(String status);
}

