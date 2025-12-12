-- Run this in phpMyAdmin to check if admin exists
USE tour_guide_system;

-- Check if users table exists
SHOW TABLES LIKE 'users';

-- Check if admin user exists
SELECT * FROM users WHERE username = 'admin';

-- If admin doesn't exist, run this to add it:
INSERT INTO users (username, password, full_name, email, phone, role) 
VALUES ('admin', '123', 'System Administrator', 'admin@tourguide.com', '+1-555-0000', 'ADMIN');

