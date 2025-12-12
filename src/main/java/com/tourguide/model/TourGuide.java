package com.tourguide.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tour_guides")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TourGuide {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false, length = 50)
    private String phone;

    @Column(length = 255)
    private String languages;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(length = 255)
    private String specialization;

    @Column(name = "image_path", length = 500)
    private String imagePath;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(length = 20)
    private String status = "ACTIVE"; // ACTIVE or INACTIVE

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

