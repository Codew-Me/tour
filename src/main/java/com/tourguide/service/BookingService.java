package com.tourguide.service;

import com.tourguide.model.Booking;
import com.tourguide.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    // Create Booking
    public Booking createBooking(Booking booking) {
        // Validate required fields
        if (booking.getTourId() == null) {
            throw new RuntimeException("Tour ID is required");
        }
        if (booking.getUserId() == null) {
            throw new RuntimeException("User ID is required");
        }
        if (booking.getCustomerName() == null || booking.getCustomerName().trim().isEmpty()) {
            throw new RuntimeException("Customer name is required");
        }
        if (booking.getCustomerEmail() == null || booking.getCustomerEmail().trim().isEmpty()) {
            throw new RuntimeException("Customer email is required");
        }
        if (booking.getNumberOfPeople() == null || booking.getNumberOfPeople() <= 0) {
            throw new RuntimeException("Number of people must be at least 1");
        }
        if (booking.getTotalPrice() == null || booking.getTotalPrice().doubleValue() <= 0) {
            throw new RuntimeException("Total price must be greater than 0");
        }
        
        // Validate email format
        if (!booking.getCustomerEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new RuntimeException("Invalid email format");
        }
        
        return bookingRepository.save(booking);
    }

    // Get All Bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get Booking by ID
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    // Get Bookings by Tour ID
    public List<Booking> getBookingsByTourId(Long tourId) {
        return bookingRepository.findByTourId(tourId);
    }

    // Get Bookings by User ID
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // Update Booking
    public Booking updateBooking(Long id, Booking bookingDetails) {
        Booking booking = bookingRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        booking.setNumberOfPeople(bookingDetails.getNumberOfPeople());
        booking.setTotalPrice(bookingDetails.getTotalPrice());
        booking.setSpecialRequests(bookingDetails.getSpecialRequests());
        if (bookingDetails.getTourGuideId() != null) {
            booking.setTourGuideId(bookingDetails.getTourGuideId());
        }
        
        return bookingRepository.save(booking);
    }

    // Delete Booking
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}

