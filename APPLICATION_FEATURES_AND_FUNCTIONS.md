# Tour Guide System - Application Features & Key Functions Documentation

## 📋 Table of Contents
1. [System Overview](#system-overview)
2. [User Roles & Access](#user-roles--access)
3. [Core Features](#core-features)
4. [Key Functions & Tools](#key-functions--tools)
5. [API Endpoints](#api-endpoints)
6. [Database Structure](#database-structure)
7. [Technical Stack](#technical-stack)

---

## 🎯 System Overview

The **Tour Guide System** is a comprehensive web-based booking platform that enables tour companies to manage their tour packages, tour guides, bookings, and customer interactions. The system provides separate interfaces for public visitors, registered users, and administrators.

### Main Purpose
- Allow customers to browse and book tour packages
- Enable tour guide selection during booking
- Provide administrators with full management capabilities
- Facilitate customer communication through contact forms

---

## 👥 User Roles & Access

### 1. **Public Visitors** (No Login Required)
- Browse available tours
- View tour details, prices, and destinations
- Send contact messages
- Register new accounts

### 2. **Registered Users**
- All public features
- Book tours with tour guide selection
- View personal booking history
- Edit existing bookings
- Cancel bookings
- Update profile information

### 3. **Administrators**
- All user features
- Full system management capabilities
- Tour management (CRUD operations)
- Tour guide management
- User management
- Booking management
- Contact message management

---

## ✨ Core Features

### 1. **Tour Management System**
**Purpose:** Manage tour packages offered by the company

**Key Capabilities:**
- **Create Tours:** Add new tour packages with complete details
  - Title, description, destination
  - Duration (days)
  - Price per person
  - Maximum participants
  - Start date
  - **Image upload** (actual file upload, not URLs)
  
- **View Tours:** Display all available tours
  - Public browsing on home page
  - Detailed tour information
  - Image gallery
  
- **Edit Tours:** Update existing tour information
  - Modify any tour details
  - Update pricing
  - Change dates or capacity
  
- **Delete Tours:** Remove tours from the system
  - Automatic booking cancellation handling

**Supported Image Formats:**
- JPG/JPEG
- PNG
- GIF
- WEBP
- Maximum file size: 10MB

---

### 2. **Tour Guide Management System**
**Purpose:** Manage available tour guides and their profiles

**Key Capabilities:**
- **Add Tour Guides:** Create guide profiles with:
  - Personal information (name, email, phone)
  - Languages spoken
  - Years of experience
  - Specialization areas
  - Bio/description
  - Profile image
  - Status (Active/Inactive)

- **Edit Guides:** Update guide information
  - Modify contact details
  - Update experience and specialization
  - Change status

- **Delete Guides:** Remove guides from system
  - Optional relationship handling (bookings remain)

- **Status Management:**
  - **Active:** Available for booking selection
  - **Inactive:** Not available for new bookings

---

### 3. **Booking System**
**Purpose:** Enable customers to book tours with guide selection

**Key Capabilities:**
- **Create Bookings:**
  - Select tour package
  - Choose number of participants
  - **Select tour guide** from active guides
  - Enter customer details (name, email, phone)
  - Add special requests (optional)
  - Automatic total price calculation (tour price × number of people)
  - Status tracking (PENDING, CONFIRMED, CANCELLED)

- **View Bookings:**
  - Users: View only their own bookings
  - Admin: View all bookings in the system
  - Detailed booking information display

- **Edit Bookings:**
  - Change number of people
  - Change selected tour guide
  - Update special requests
  - Automatic price recalculation

- **Cancel Bookings:**
  - Users can cancel their own bookings
  - Admin can cancel any booking
  - Permanent deletion from system

---

### 4. **User Management System**
**Purpose:** Handle user accounts and authentication

**Key Capabilities:**
- **User Registration:**
  - Create new accounts with username/password
  - Store personal information (full name, email, phone, address)
  - Profile image upload capability
  - Default role: USER

- **User Login:**
  - Username/password authentication
  - Session-based access control
  - Role-based dashboard redirection
  - Password security (stored encrypted)

- **Profile Management:**
  - Update personal information
  - Change contact details
  - Upload/change profile image
  - View account details

- **Admin User Management:**
  - View all registered users
  - Delete user accounts
  - View user details

**Default Admin Account:**
- Username: `admin`
- Password: `123`

---

### 5. **Contact Message System**
**Purpose:** Facilitate customer communication with administrators

**Key Capabilities:**
- **Public Contact Form:**
  - Anyone can send messages (no login required)
  - Fields: Name, Email, Phone, Subject, Message
  - Messages stored in database

- **Message Management (Admin):**
  - View all contact messages
  - Status tracking:
    - **NEW:** Unread message
    - **READ:** Message viewed
    - **REPLIED:** Response sent
  - Mark messages as read/replied
  - Delete messages
  - Timestamp tracking (created_at, replied_at)

---

### 6. **Image Upload System**
**Purpose:** Handle image files for tours and user profiles

**Key Capabilities:**
- **File Upload:**
  - Actual file upload (not URL input)
  - Files stored in `uploads/` directory
  - Automatic unique file naming
  - Prevents file name conflicts

- **Supported Features:**
  - Multiple image formats (JPG, PNG, GIF, WEBP)
  - File size validation (max 10MB)
  - Automatic file path generation
  - Image display in UI

---

## 🛠️ Key Functions & Tools

### Backend API Functions

#### **TourController Functions:**
1. `POST /api/tours` - Create new tour
2. `GET /api/tours` - Get all tours
3. `GET /api/tours/{id}` - Get tour by ID
4. `PUT /api/tours/{id}` - Update tour
5. `DELETE /api/tours/{id}` - Delete tour

#### **BookingController Functions:**
1. `POST /api/bookings` - Create new booking
2. `GET /api/bookings` - Get all bookings
3. `GET /api/bookings/{id}` - Get booking by ID
4. `GET /api/bookings/tour/{tourId}` - Get bookings by tour
5. `GET /api/bookings/user/{userId}` - Get bookings by user
6. `PUT /api/bookings/{id}` - Update booking
7. `DELETE /api/bookings/{id}` - Delete booking

#### **TourGuideController Functions:**
1. `POST /api/tour-guides` - Add new guide
2. `GET /api/tour-guides` - Get all guides
3. `GET /api/tour-guides/{id}` - Get guide by ID
4. `GET /api/tour-guides/active` - Get active guides only
5. `PUT /api/tour-guides/{id}` - Update guide
6. `DELETE /api/tour-guides/{id}` - Delete guide

#### **AuthController Functions:**
1. `POST /api/auth/register` - Register new user
2. `POST /api/auth/login` - User login
3. `GET /api/auth/user/{id}` - Get user by ID

#### **UserController Functions:**
1. `GET /api/users` - Get all users (Admin)
2. `GET /api/users/{id}` - Get user by ID
3. `PUT /api/users/{id}` - Update user
4. `DELETE /api/users/{id}` - Delete user

#### **ContactMessageController Functions:**
1. `POST /api/contact` - Submit contact message
2. `GET /api/contact` - Get all messages (Admin)
3. `PUT /api/contact/{id}/reply` - Mark as replied
4. `DELETE /api/contact/{id}` - Delete message

#### **FileUploadController Functions:**
1. `POST /api/upload` - Upload image file
2. Returns file path for storage in database

---

### Frontend Tools & Features

#### **User Dashboard Tools:**
1. **Tour Browser:**
   - Display all available tours
   - Filter/search functionality
   - Detailed tour cards with images

2. **Booking Interface:**
   - Tour selection dropdown
   - Participant number input
   - Tour guide selection dropdown (shows only active guides)
   - Special requests text area
   - Real-time price calculation
   - Booking confirmation

3. **Booking Management:**
   - List view of all user bookings
   - Edit booking modal/form
   - Delete/cancel functionality
   - Status indicators

4. **Profile Editor:**
   - Form-based profile update
   - Image upload for profile picture
   - Field validation
   - Save/cancel options

#### **Admin Dashboard Tools:**
1. **Tour Management Panel:**
   - Create tour form with all fields
   - Image upload widget
   - Tour list with edit/delete actions
   - Quick actions menu

2. **Tour Guide Management Panel:**
   - Add guide form
   - Guide list with status indicators
   - Edit/delete actions
   - Status toggle (Active/Inactive)

3. **User Management Panel:**
   - User list table
   - User details view
   - Delete user functionality

4. **Booking Management Panel:**
   - All bookings overview
   - Filter by status
   - Booking details view
   - Delete functionality

5. **Contact Messages Panel:**
   - Message list with status
   - Mark as read/replied buttons
   - Delete functionality
   - Message detail view

---

## 🗄️ Database Structure

### Entity Relationships:
```
User (1) ──< (N) Booking
Tour (1) ──< (N) Booking
TourGuide (0..1) ──< (N) Booking
ContactMessage (standalone)
```

### Tables:
1. **users** - User accounts (id, username, password, full_name, email, phone, address, profile_image, role, created_at, updated_at)
2. **tours** - Tour packages (id, title, description, destination, duration_days, price, max_participants, start_date, image_path, created_at, updated_at)
3. **tour_guides** - Guide profiles (id, name, email, phone, languages, experience_years, specialization, image_path, bio, status, created_at)
4. **bookings** - Booking records (id, tour_id, user_id, tour_guide_id, customer_name, customer_email, customer_phone, number_of_people, total_price, booking_date, special_requests, status)
5. **contact_messages** - Contact submissions (id, name, email, phone, subject, message, status, created_at, replied_at)

---

## 💻 Technical Stack

### Backend:
- **Framework:** Spring Boot 3.1.5
- **ORM:** Spring Data JPA
- **Database:** MySQL 8.0
- **Build Tool:** Maven
- **Libraries:** Lombok
- **File Upload:** Spring MultipartFile

### Frontend:
- **Markup:** HTML5
- **Styling:** CSS3 (Responsive Design)
- **Scripting:** Vanilla JavaScript (No frameworks)
- **Authentication:** Session Storage
- **API Communication:** Fetch API

### Database:
- **DBMS:** MySQL
- **Management Tool:** phpMyAdmin (via XAMPP)

---

## 🔑 Key Business Logic

### Booking Price Calculation:
```
Total Price = Tour Price × Number of People
```

### Tour Guide Selection:
- Only **Active** guides appear in booking dropdown
- Guide selection is **optional** (can be null)
- Admin can change guide status anytime

### Booking Status Flow:
```
PENDING → CONFIRMED → CANCELLED
```

### User Role Hierarchy:
```
ADMIN > USER > PUBLIC
```

### Image Storage:
- Files stored in: `uploads/` directory
- Unique naming: `timestamp_originalfilename.ext`
- Path stored in database as relative path

---

## 🎨 User Interface Features

### Design Characteristics:
- **Responsive Design:** Works on desktop, tablet, mobile
- **Clean Layout:** Modern, professional appearance
- **Color Coding:** Status indicators, role badges
- **Form Validation:** Client-side and server-side
- **Error Handling:** User-friendly error messages
- **Loading States:** Visual feedback during operations

### Navigation:
- **Header:** Logo, navigation menu, user status
- **Footer:** Quick links, copyright information
- **Sidebar:** Dashboard-specific navigation (Admin/User)
- **Breadcrumbs:** Current page location

---

## 📊 System Capabilities Summary

### For End Users:
✅ Browse tours without registration
✅ Create account easily
✅ Book tours with guide selection
✅ Manage their bookings
✅ Update profile information
✅ Contact support

### For Administrators:
✅ Full CRUD operations on all entities
✅ Image file management
✅ User account management
✅ Booking oversight
✅ Customer communication management
✅ System-wide control

---

## 🚀 Unique Selling Points

1. **File-Based Image Upload:** No URL input required - actual file uploads
2. **Tour Guide Selection:** Users choose their preferred guide during booking
3. **Booking Editing:** Users can modify bookings after creation
4. **Role-Based Access:** Seamless admin/user/public access control
5. **Contact Management:** Built-in customer communication system
6. **Status Tracking:** Comprehensive status management for bookings and messages

---

## 📝 Notes

- All API endpoints support CORS for cross-origin requests
- Session-based authentication using browser sessionStorage
- Automatic timestamp tracking (created_at, updated_at)
- Foreign key constraints with appropriate cascade/set null rules
- Input validation at both frontend and backend levels
- Error handling with appropriate HTTP status codes

---

**Document Version:** 1.0  
**Last Updated:** 2025  
**System:** Tour Guide Booking Platform

