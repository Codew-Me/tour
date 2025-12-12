# 🌍 Enhanced Tour Guide System - Complete Guide

## 🎉 System Overview

A fully-featured tour guide booking system with:
- ✅ Public home page
- ✅ User registration & authentication
- ✅ Admin dashboard with full management capabilities
- ✅ User dashboard for booking and profile management
- ✅ Image upload functionality (not URLs)
- ✅ Tour guide selection system
- ✅ Contact message system
- ✅ Booking management (create, edit, delete)

## 🔐 Default Credentials

### Admin Account
- **Username:** `admin`
- **Password:** `123`

### Create User Account
- Register through the registration page
- Users can then login and book tours

## 📋 Complete Feature List

### For Everyone (Public Access)
1. ✅ **Home Page** - View tours, features, and about section
2. ✅ **Browse Tours** - See all available tour packages
3. ✅ **Contact Page** - Send messages to admin
4. ✅ **Registration** - Create new user account
5. ✅ **Login** - Access user/admin dashboard

### For Registered Users
1. ✅ **Browse & Book Tours** - View and book available tours
2. ✅ **Select Tour Guide** - Choose from active tour guides
3. ✅ **My Bookings** - View all personal bookings
4. ✅ **Edit Bookings** - Modify booking details
5. ✅ **Cancel Bookings** - Delete unwanted bookings
6. ✅ **Profile Management** - Update personal information

### For Admin
1. ✅ **Tour Management**
   - Create tours with image upload
   - Edit existing tours
   - Delete tours
   - Upload tour images (files, not URLs)

2. ✅ **Tour Guide Management**
   - Add new tour guides
   - Edit guide information
   - Delete tour guides
   - Set guide status (Active/Inactive)

3. ✅ **User Management**
   - View all registered users
   - Delete users
   - View user details

4. ✅ **Booking Management**
   - View all bookings
   - See booking details
   - Delete bookings

5. ✅ **Contact Messages**
   - View all customer messages
   - Mark as replied
   - Delete messages

## 🗄️ Database Schema

### Tables Created
1. **users** - User accounts (admin and regular users)
2. **tours** - Tour packages
3. **tour_guides** - Available tour guides
4. **bookings** - Tour bookings with user and guide
5. **contact_messages** - Contact form submissions

### Relationships
- Bookings → Users (Foreign Key)
- Bookings → Tours (Foreign Key)
- Bookings → Tour Guides (Foreign Key, optional)

## 🚀 Setup Instructions

### Step 1: Database Setup

1. Start XAMPP and run Apache + MySQL
2. Open phpMyAdmin: `http://localhost/phpmyadmin`
3. Import: `database/tour_guide_system.sql`
4. Verify 5 tables created:
   - users (with admin account)
   - tours (with 4 sample tours)
   - tour_guides (with 4 sample guides)
   - bookings
   - contact_messages

### Step 2: Backend Setup

```bash
cd C:\xampp\htdocs\tour

# Start the Spring Boot server
mvn spring-boot:run

# Or use the batch file
run.bat
```

Wait for: "Started TourGuideApplication"

### Step 3: Access the Application

1. **Home Page:** Open `frontend/home.html` in browser
2. **Or use:** `http://localhost/tour/frontend/home.html` (via XAMPP)

## 📁 File Structure

```
tour/
├── database/
│   └── tour_guide_system.sql          # Enhanced database with all tables
│
├── src/main/java/com/tourguide/
│   ├── TourGuideApplication.java      # Main application
│   │
│   ├── model/
│   │   ├── User.java                  # ✨ NEW
│   │   ├── TourGuide.java            # ✨ NEW
│   │   ├── ContactMessage.java        # ✨ NEW
│   │   ├── Tour.java                  # Updated
│   │   └── Booking.java               # Updated
│   │
│   ├── repository/
│   │   ├── UserRepository.java        # ✨ NEW
│   │   ├── TourGuideRepository.java   # ✨ NEW
│   │   ├── ContactMessageRepository.java # ✨ NEW
│   │   ├── TourRepository.java
│   │   └── BookingRepository.java     # Updated
│   │
│   ├── service/
│   │   ├── UserService.java           # ✨ NEW
│   │   ├── TourGuideService.java      # ✨ NEW
│   │   ├── ContactMessageService.java # ✨ NEW
│   │   ├── TourService.java           # Updated
│   │   └── BookingService.java        # Updated
│   │
│   └── controller/
│       ├── AuthController.java        # ✨ NEW - Login/Register
│       ├── UserController.java        # ✨ NEW - User management
│       ├── TourGuideController.java   # ✨ NEW - Guide management
│       ├── ContactMessageController.java # ✨ NEW - Messages
│       ├── FileUploadController.java  # ✨ NEW - Image upload
│       ├── TourController.java        # Updated
│       └── BookingController.java     # Updated
│
├── src/main/resources/
│   └── application.properties         # Updated with file upload config
│
├── frontend/
│   ├── home.html                      # ✨ NEW - Public home page
│   ├── login.html                     # ✨ NEW - Login page
│   ├── register.html                  # ✨ NEW - Registration page
│   ├── contact.html                   # ✨ NEW - Contact page
│   ├── user-dashboard.html            # ✨ NEW - User dashboard
│   ├── user-dashboard.js              # ✨ NEW - User dashboard logic
│   ├── admin-dashboard.html           # ✨ NEW - Admin dashboard
│   ├── admin-dashboard.js             # ✨ NEW - Admin dashboard logic
│   ├── styles.css                     # Updated with new styles
│   ├── index.html                     # OLD (can be removed)
│   └── script.js                      # OLD (can be removed)
│
├── uploads/                           # Created automatically for images
│
├── pom.xml                            # Updated with file upload dependency
└── README.md                          # Documentation
```

## 🎯 How to Use the System

### As a Visitor (No Login Required)

1. **Visit Home Page** (`home.html`)
   - View featured tours
   - Read about the company
   - See features
   - Access contact page

2. **Browse Tours**
   - Scroll to tours section
   - View tour details, prices, destinations
   - Must login to book

3. **Send Contact Message**
   - Go to Contact page
   - Fill in the form
   - Submit message (admin can view it)

4. **Register Account**
   - Click "Register" button
   - Fill in personal details
   - Create username and password
   - Submit to create account

### As a Registered User

1. **Login**
   - Click "Login" button
   - Enter username and password
   - Redirected to User Dashboard

2. **Browse & Book Tours**
   - View all available tours
   - Click "Book Now" on desired tour
   - Select number of people
   - **Choose a tour guide** from dropdown
   - Add special requests (optional)
   - Confirm booking

3. **Manage Bookings**
   - Go to "My Bookings" tab
   - View all your bookings
   - **Edit** bookings:
     - Change number of people
     - Change tour guide
     - Update special requests
   - **Cancel** bookings by clicking delete

4. **Update Profile**
   - Go to "My Profile" tab
   - Update personal information
   - Save changes

### As Admin

1. **Login with Admin Credentials**
   - Username: `admin`
   - Password: `123`
   - Redirected to Admin Dashboard

2. **Manage Tours**
   - **Add New Tour:**
     - Fill in tour details
     - **Upload image file** (not URL!)
     - Submit to create
   - **Edit Tour:**
     - Click "Edit" on any tour
     - Modify details
     - Upload new image if needed
     - Save changes
   - **Delete Tour:**
     - Click "Delete" button
     - Confirm deletion

3. **Manage Tour Guides**
   - **Add Guide:**
     - Enter name, email, phone
     - Specify languages and experience
     - Set specialization
     - Choose status (Active/Inactive)
   - **Edit Guide:**
     - Update guide information
     - Change status
   - **Delete Guide:**
     - Remove tour guide from system

4. **View Registered Users**
   - See all registered users
   - View user details
   - Delete users if needed

5. **View All Bookings**
   - See bookings from all users
   - View complete booking details
   - Delete bookings if necessary

6. **Manage Contact Messages**
   - View all customer messages
   - Read message details
   - Mark as "Replied"
   - Delete messages

## 🔧 API Endpoints Summary

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user
- `GET /api/auth/user/{id}` - Get user by ID

### Users
- `GET /api/users` - Get all users (Admin)
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user (Admin)

### Tours
- `POST /api/tours` - Create tour (Admin)
- `GET /api/tours` - Get all tours
- `GET /api/tours/{id}` - Get tour by ID
- `PUT /api/tours/{id}` - Update tour (Admin)
- `DELETE /api/tours/{id}` - Delete tour (Admin)

### Tour Guides
- `POST /api/tourguides` - Create guide (Admin)
- `GET /api/tourguides` - Get all guides
- `GET /api/tourguides/active` - Get active guides
- `GET /api/tourguides/{id}` - Get guide by ID
- `PUT /api/tourguides/{id}` - Update guide (Admin)
- `DELETE /api/tourguides/{id}` - Delete guide (Admin)

### Bookings
- `POST /api/bookings` - Create booking (User)
- `GET /api/bookings` - Get all bookings (Admin)
- `GET /api/bookings/{id}` - Get booking by ID
- `GET /api/bookings/user/{userId}` - Get user's bookings
- `PUT /api/bookings/{id}` - Update booking (User)
- `DELETE /api/bookings/{id}` - Delete booking

### Contact Messages
- `POST /api/contact` - Send message
- `GET /api/contact` - Get all messages (Admin)
- `PUT /api/contact/{id}/replied` - Mark as replied (Admin)
- `DELETE /api/contact/{id}` - Delete message (Admin)

### File Upload
- `POST /api/upload/image` - Upload image file
- `GET /api/upload/images/{filename}` - Get image
- `DELETE /api/upload/images/{filename}` - Delete image

## 🎨 Key Features Implemented

### ✅ Authentication System
- User registration with validation
- Login with session management
- Role-based access (USER vs ADMIN)
- Separate dashboards for users and admin

### ✅ Image Upload (Not URLs!)
- Admin can upload actual image files
- Files stored in `uploads/` directory
- Automatic file naming with UUID
- Image validation (only image files accepted)
- Images displayed in tour listings

### ✅ Tour Guide System
- Admin creates and manages tour guides
- Users select tour guide when booking
- Guide information includes:
  - Languages spoken
  - Years of experience
  - Specialization
  - Bio and contact info
  - Active/Inactive status

### ✅ Enhanced Booking System
- Users can create bookings
- **Users can edit their own bookings**
- Change number of people
- Change tour guide
- Update special requests
- Cancel bookings

### ✅ Contact System
- Public contact form
- Admin can view all messages
- Mark messages as replied
- Delete messages

### ✅ User Management
- Admin views all registered users
- Admin can delete users
- Users can update their own profiles

## 🌟 User Experience

### Beautiful UI
- Modern, responsive design
- Gradient backgrounds
- Card-based layouts
- Smooth animations
- Mobile-friendly

### Easy Navigation
- Clear home page
- Simple login/registration
- Intuitive dashboards
- Tab-based navigation
- Modal dialogs for forms

### Complete Workflow
1. Visitor → Browse → Register
2. User → Login → Book Tour → Select Guide
3. User → Manage Bookings → Edit/Cancel
4. Admin → Full System Control

## 📊 Database Pre-populated Data

### Default Admin
- Username: `admin`
- Password: `123`
- Role: ADMIN

### Sample Tours (4)
1. Bali Beach Paradise
2. Tokyo City Explorer
3. Paris Romantic Getaway
4. Safari Adventure Kenya

### Sample Tour Guides (4)
1. Michael Johnson - Cultural & Historical
2. Sarah Chen - Asian Adventures
3. David Martinez - Adventure & Wildlife
4. Emma Thompson - European Tours

## 🔒 Security Notes

⚠️ **Important:** This is a development system. For production:
- Implement proper password hashing (BCrypt)
- Add JWT or session-based authentication
- Enable HTTPS
- Add input validation and sanitization
- Implement CSRF protection
- Add rate limiting

## ✅ Testing Checklist

### Public Access
- [ ] Home page loads
- [ ] Tours are visible
- [ ] Contact form works
- [ ] Registration works
- [ ] Login works

### User Functions
- [ ] User can login
- [ ] User sees tours
- [ ] User can book tour
- [ ] User can select tour guide
- [ ] User can view bookings
- [ ] User can edit bookings
- [ ] User can cancel bookings
- [ ] User can update profile

### Admin Functions
- [ ] Admin can login
- [ ] Admin can create tour with image
- [ ] Admin can edit tour
- [ ] Admin can delete tour
- [ ] Admin can add tour guide
- [ ] Admin can edit tour guide
- [ ] Admin can delete tour guide
- [ ] Admin can view users
- [ ] Admin can delete users
- [ ] Admin can view all bookings
- [ ] Admin can view contact messages

## 🎉 Success!

Your enhanced Tour Guide System is now complete with:
- ✅ Public home page
- ✅ User registration & login
- ✅ Admin with credentials (admin/123)
- ✅ Image upload (not URLs)
- ✅ Tour guide selection
- ✅ Booking management
- ✅ Contact system
- ✅ Full CRUD operations

**Enjoy your fully-featured tour booking system!** 🌍✈️

