-- Migration Script for Tours Table Update
-- Run this script if you already have an existing database with old tours table structure
-- This will update the tours table to support:
-- 1. Optional start_date (no longer required)
-- 2. Multiple images (image_path can store comma-separated image paths up to 1000 characters)

USE tour_guide_system;

-- Backup existing tours data
CREATE TABLE IF NOT EXISTS tours_backup AS SELECT * FROM tours;

-- Drop the old tours table
DROP TABLE IF EXISTS tours;

-- Recreate tours table with new structure
CREATE TABLE tours (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    destination VARCHAR(255) NOT NULL,
    duration_days INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    max_participants INT NOT NULL,
    start_date DATE,
    image_path VARCHAR(1000),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Restore data from backup (if you want to keep existing tours)
-- Uncomment the following lines if you want to restore data:
-- INSERT INTO tours SELECT * FROM tours_backup;
-- DROP TABLE tours_backup;

-- Note: You may need to recreate the foreign key constraints for bookings table
ALTER TABLE bookings 
ADD CONSTRAINT fk_booking_tour FOREIGN KEY (tour_id) REFERENCES tours(id) ON DELETE CASCADE;

-- Verification
SELECT 'Migration completed! Tours table updated successfully.' AS Status;
