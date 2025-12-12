package com.tourguide.service;

import com.tourguide.model.Tour;
import com.tourguide.repository.TourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TourService {
    
    @Autowired
    private TourRepository tourRepository;

    // Create Tour
    public Tour createTour(Tour tour) {
        return tourRepository.save(tour);
    }

    // Get All Tours
    public List<Tour> getAllTours() {
        return tourRepository.findAll();
    }

    // Get Tour by ID
    public Optional<Tour> getTourById(Long id) {
        return tourRepository.findById(id);
    }

    // Update Tour
    public Tour updateTour(Long id, Tour tourDetails) {
        Tour tour = tourRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tour not found with id: " + id));
        
        tour.setTitle(tourDetails.getTitle());
        tour.setDescription(tourDetails.getDescription());
        tour.setDestination(tourDetails.getDestination());
        tour.setDurationDays(tourDetails.getDurationDays());
        tour.setPrice(tourDetails.getPrice());
        tour.setMaxParticipants(tourDetails.getMaxParticipants());
        tour.setStartDate(tourDetails.getStartDate());
        if (tourDetails.getImagePath() != null) {
            tour.setImagePath(tourDetails.getImagePath());
        }
        
        return tourRepository.save(tour);
    }

    // Delete Tour
    public void deleteTour(Long id) {
        Tour tour = tourRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tour not found with id: " + id));
        tourRepository.delete(tour);
    }
}

