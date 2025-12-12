package com.tourguide.service;

import com.tourguide.model.TourGuide;
import com.tourguide.repository.TourGuideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TourGuideService {
    
    @Autowired
    private TourGuideRepository tourGuideRepository;

    // Create tour guide
    public TourGuide createTourGuide(TourGuide tourGuide) {
        return tourGuideRepository.save(tourGuide);
    }

    // Get all tour guides
    public List<TourGuide> getAllTourGuides() {
        return tourGuideRepository.findAll();
    }

    // Get active tour guides
    public List<TourGuide> getActiveTourGuides() {
        return tourGuideRepository.findByStatus("ACTIVE");
    }

    // Get tour guide by ID
    public Optional<TourGuide> getTourGuideById(Long id) {
        return tourGuideRepository.findById(id);
    }

    // Update tour guide
    public TourGuide updateTourGuide(Long id, TourGuide tourGuideDetails) {
        TourGuide tourGuide = tourGuideRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tour guide not found"));
        
        tourGuide.setName(tourGuideDetails.getName());
        tourGuide.setEmail(tourGuideDetails.getEmail());
        tourGuide.setPhone(tourGuideDetails.getPhone());
        tourGuide.setLanguages(tourGuideDetails.getLanguages());
        tourGuide.setExperienceYears(tourGuideDetails.getExperienceYears());
        tourGuide.setSpecialization(tourGuideDetails.getSpecialization());
        tourGuide.setBio(tourGuideDetails.getBio());
        tourGuide.setStatus(tourGuideDetails.getStatus());
        if (tourGuideDetails.getImagePath() != null) {
            tourGuide.setImagePath(tourGuideDetails.getImagePath());
        }
        
        return tourGuideRepository.save(tourGuide);
    }

    // Delete tour guide
    public void deleteTourGuide(Long id) {
        tourGuideRepository.deleteById(id);
    }
}

