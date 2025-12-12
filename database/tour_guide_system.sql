-- Tour Guide System Database
-- Import this file in phpMyAdmin to create the database

CREATE DATABASE IF NOT EXISTS tour_guide_system;
USE tour_guide_system;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50),
    address TEXT,
    profile_image VARCHAR(500),
    role VARCHAR(20) DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Tour Guides Table
CREATE TABLE IF NOT EXISTS tour_guides (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50) NOT NULL,
    languages VARCHAR(255),
    experience_years INT,
    specialization VARCHAR(255),
    image_path VARCHAR(500),
    bio TEXT,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tours Table
CREATE TABLE IF NOT EXISTS tours (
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

-- Bookings Table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    tour_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    tour_guide_id BIGINT,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    customer_phone VARCHAR(50),
    number_of_people INT NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    booking_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    special_requests TEXT,
    status VARCHAR(50) DEFAULT 'PENDING',
    FOREIGN KEY (tour_id) REFERENCES tours(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (tour_guide_id) REFERENCES tour_guides(id) ON DELETE SET NULL
);

-- Contact Messages Table
CREATE TABLE IF NOT EXISTS contact_messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(50),
    subject VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'NEW',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    replied_at TIMESTAMP NULL
);

-- Insert default admin user (password: 123)
INSERT INTO users (username, password, full_name, email, phone, role) VALUES
('admin', '123', 'System Administrator', 'admin@tourguide.com', '+1-555-0000', 'ADMIN');

-- Insert sample tour guides
INSERT INTO tour_guides (name, email, phone, languages, experience_years, specialization, bio, status) VALUES
('Michael Johnson', 'michael.j@tourguide.com', '+1-555-1001', 'English, Spanish, French', 8, 'Cultural & Historical Tours', 'Experienced guide specializing in cultural heritage and historical landmarks.', 'ACTIVE'),
('Sarah Chen', 'sarah.chen@tourguide.com', '+1-555-1002', 'English, Mandarin, Japanese', 6, 'Asian Adventures', 'Expert in Asian destinations with focus on authentic local experiences.', 'ACTIVE'),
('David Martinez', 'david.m@tourguide.com', '+1-555-1003', 'English, Spanish, Portuguese', 10, 'Adventure & Wildlife', 'Adventure specialist with extensive experience in safari and wildlife tours.', 'ACTIVE'),
('Emma Thompson', 'emma.t@tourguide.com', '+1-555-1004', 'English, French, Italian', 7, 'European Tours', 'Passionate about European culture, art, and cuisine.', 'ACTIVE');

-- Insert sample tours
INSERT INTO tours (title, description, destination, duration_days, price, max_participants, start_date, image_path) VALUES
('Bali Beach Paradise', 'Experience the beautiful beaches and culture of Bali with pristine beaches, ancient temples, and vibrant local markets.', 'Bali, Indonesia', 7, 1200.00, 20, '2025-11-01', 'bali.jpg'),
('Tokyo City Explorer', 'Discover the vibrant city of Tokyo with guided tours through modern districts, traditional temples, and amazing cuisine.', 'Tokyo, Japan', 5, 1800.00, 15, '2025-12-15', 'tokyo.jpg'),
('Paris Romantic Getaway', 'Visit the city of love and explore iconic landmarks including the Eiffel Tower, Louvre, and charming Parisian streets.', 'Paris, France', 6, 2200.00, 12, '2025-11-20', 'paris.jpg'),
('Safari Adventure Kenya', 'Wildlife safari adventure in the heart of Africa. Experience the Big Five and witness the Great Migration.', 'Nairobi, Kenya', 10, 3500.00, 10, '2025-10-10', 'kenya.jpg');

