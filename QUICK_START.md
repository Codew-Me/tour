# 🚀 Quick Start Guide - Enhanced Tour Guide System

## ⚡ Get Started in 3 Steps

### Step 1: Import Database (2 minutes)
1. Start **XAMPP** → Start **MySQL**
2. Open **phpMyAdmin**: `http://localhost/phpmyadmin`
3. Click **Import** → Choose `database/tour_guide_system.sql`
4. Click **Go**
5. ✅ Done! 5 tables created with sample data

### Step 2: Start Backend (1 minute)
```bash
cd C:\xampp\htdocs\tour
mvn spring-boot:run
```
**OR** double-click `run.bat`

Wait for: **"Started TourGuideApplication"**

✅ Backend running on `http://localhost:8080`

### Step 3: Open Frontend (30 seconds)
Double-click: `frontend/home.html`

✅ System is ready!

---

## 🎯 First Time Using the System?

### Try These Actions:

#### 1️⃣ Register as a User (1 minute)
1. Click **"Register"** button
2. Fill in your details
3. Create username & password
4. Submit

#### 2️⃣ Login and Book a Tour (2 minutes)
1. Click **"Login"** button
2. Enter your credentials
3. Browse tours
4. Click **"Book Now"**
5. Select number of people
6. **Choose a tour guide**
7. Add special requests (optional)
8. Confirm booking

#### 3️⃣ Try Admin Functions (2 minutes)
1. Logout (if logged in as user)
2. Login as Admin:
   - Username: **admin**
   - Password: **123**
3. Add a new tour:
   - Fill in details
   - **Upload an image** (from your computer!)
   - Submit
4. Add a tour guide
5. View all users and bookings

---

## 📍 Page Links

### Public Pages
- **Home:** `frontend/home.html`
- **Login:** `frontend/login.html`
- **Register:** `frontend/register.html`
- **Contact:** `frontend/contact.html`

### After Login
- **User Dashboard:** Auto-redirected after user login
- **Admin Dashboard:** Auto-redirected after admin login

---

## 🔐 Default Login Credentials

### Admin Account
```
Username: admin
Password: 123
```

### Create Your Own User
Register through the registration page!

---

## ✨ Key Features to Test

### As a User:
- [x] Browse tours on home page
- [x] Register account
- [x] Login
- [x] Book tour with tour guide selection
- [x] Edit booking
- [x] Cancel booking
- [x] Update profile
- [x] Send contact message

### As Admin:
- [x] Login with admin credentials
- [x] Create tour with image upload
- [x] Edit tour
- [x] Delete tour
- [x] Add tour guide
- [x] Edit tour guide
- [x] Delete tour guide
- [x] View registered users
- [x] View all bookings
- [x] View contact messages

---

## 🐛 Troubleshooting

### Backend won't start?
```bash
# Check Java version
java -version

# Should be Java 17 or higher
# If not installed, download from oracle.com
```

### Database connection error?
1. Ensure MySQL is running in XAMPP
2. Verify database name: `tour_guide_system`
3. Check credentials in `application.properties`

### Frontend not loading?
1. Make sure backend is running (Step 2)
2. Open browser console (F12) to check errors
3. Verify API_URL in JavaScript files: `http://localhost:8080/api`

### Image upload not working?
1. Check `uploads/` directory exists in project root
2. Ensure image file is under 10MB
3. Only image files (.jpg, .png, .gif, .webp) are allowed

---

## 📊 What's Pre-loaded?

### ✅ 1 Admin Account
- Ready to use: admin/123

### ✅ 4 Sample Tours
- Bali, Tokyo, Paris, Kenya

### ✅ 4 Tour Guides
- Michael, Sarah, David, Emma
- Different specializations
- Ready for booking selection

---

## 🎬 Recommended Testing Flow

### Flow 1: User Experience (5 minutes)
1. Open home page
2. Browse tours
3. Click "Register"
4. Create account
5. Login
6. Book a tour (select guide!)
7. View "My Bookings"
8. Edit a booking
9. Update profile

### Flow 2: Admin Experience (5 minutes)
1. Login as admin (admin/123)
2. Create new tour:
   - Upload image file
   - Fill details
3. Add new tour guide
4. Go to "Registered Users" - see your created user
5. Go to "All Bookings" - see user's booking
6. Go to "Contact Messages"
7. Try editing/deleting items

### Flow 3: Contact System (2 minutes)
1. Logout
2. Go to Contact page
3. Send a message
4. Login as admin
5. View message in "Contact Messages"
6. Mark as replied

---

## 🎉 You're All Set!

Your enhanced Tour Guide System is now running with:
- ✅ Public home page
- ✅ User authentication
- ✅ Admin panel (admin/123)
- ✅ Image uploads
- ✅ Tour guide selection
- ✅ Booking management
- ✅ Contact system

**Start exploring and testing all features!** 🌍

Need help? Check `ENHANCED_SYSTEM_GUIDE.md` for detailed documentation.

