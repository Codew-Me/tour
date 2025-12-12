package com.tourguide.controller;

import com.tourguide.model.TourGuide;
import com.tourguide.service.TourGuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tourguides")
@CrossOrigin(origins = "*")
public class TourGuideController {
    
    @Autowired
    private TourGuideService tourGuideService;

    // Create tour guide
    @PostMapping
    public ResponseEntity<TourGuide> createTourGuide(@RequestBody TourGuide tourGuide) {
        try {
            TourGuide created = tourGuideService.createTourGuide(tourGuide);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get all tour guides
    @GetMapping
    public ResponseEntity<List<TourGuide>> getAllTourGuides() {
        try {
            List<TourGuide> tourGuides = tourGuideService.getAllTourGuides();
            return new ResponseEntity<>(tourGuides, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get active tour guides
    @GetMapping("/active")
    public ResponseEntity<List<TourGuide>> getActiveTourGuides() {
        try {
            List<TourGuide> tourGuides = tourGuideService.getActiveTourGuides();
            return new ResponseEntity<>(tourGuides, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Get tour guide by ID
    @GetMapping("/{id}")
    public ResponseEntity<TourGuide> getTourGuideById(@PathVariable Long id) {
        return tourGuideService.getTourGuideById(id)
            .map(guide -> new ResponseEntity<>(guide, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update tour guide
    @PutMapping("/{id}")
    public ResponseEntity<TourGuide> updateTourGuide(@PathVariable Long id, @RequestBody TourGuide tourGuide) {
        try {
            TourGuide updated = tourGuideService.updateTourGuide(id, tourGuide);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete tour guide
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteTourGuide(@PathVariable Long id) {
        try {
            tourGuideService.deleteTourGuide(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

