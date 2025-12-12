# 🚀 How to Run the Tour Guide System

## Prerequisites Check
Before running, ensure you have:
- ✅ Java 17 or higher installed
- ✅ Maven installed
- ✅ XAMPP installed (for MySQL database)
- ✅ MySQL service running in XAMPP

---

## Step-by-Step Run Instructions

### Step 1: Import Database (ONE TIME ONLY)

1. **Start XAMPP** → Click **Start** for **MySQL**
2. Open browser → Go to `http://localhost/phpmyadmin`
3. Click **Import** tab
4. Click **Choose File** → Select: `database/tour_guide_system.sql`
5. Click **Go** at the bottom
6. ✅ Wait for "Import successful" message

### Step 2: Start the Backend Server

**Option A: Using the Batch File (Easiest)**
- Simply **double-click** `run.bat`

**Option B: Using Command Prompt**
```bash
cd C:\xampp\htdocs\tour
mvn spring-boot:run
```

**Wait for:** `Started TourGuideApplication`

✅ Backend will be running on `http://localhost:8081` (port 8081)

### Step 3: Open the Frontend

**Simply double-click:** `frontend/home.html`

Or manually open in browser:
- Right-click `frontend/home.html` → Open with → Your browser

✅ System is now running!

---

## 🎯 First Time Login

### Admin Account (Pre-configured)
```
Username: admin
Password: 123
```

### User Account
- Click **Register** on the home page
- Create your own account
- Login with your credentials

---

## 🎬 Testing the System

### As a User:
1. Browse tours on home page
2. Register an account
3. Login
4. Book a tour (select tour guide!)
5. View "My Bookings"
6. Edit/Cancel bookings

### As Admin:
1. Login with admin/123
2. Create new tours
3. Upload tour images
4. Add tour guides
5. View all users
6. View all bookings
7. Manage contact messages

---

## 🐛 Troubleshooting

### "Java is not installed" error
- Download and install Java 17+ from oracle.com
- Add Java to system PATH

### "Maven is not installed" error
- Download Maven from maven.apache.org
- Add Maven to system PATH

### Database connection error
- Make sure MySQL is running in XAMPP Control Panel
- Verify database name: `tour_guide_system`
- Check database exists in phpMyAdmin

### Backend won't start
- Check if port 8081 is already in use
- Close any other applications using port 8081
- Try restarting XAMPP MySQL

### Frontend not working
- Make sure backend is running first
- Open browser console (F12) to see errors
- Check API URL in console

### Image upload not working
- Verify `uploads/` folder exists in project root
- Ensure image file is under 10MB
- Only .jpg, .png, .gif, .webp allowed

---

## 📍 Important URLs

- **Backend API:** http://localhost:8081
- **phpMyAdmin:** http://localhost/phpmyadmin
- **Frontend:** file:///C:/xampp/htdocs/tour/frontend/home.html

---

## ✅ Quick Checklist

- [ ] MySQL is running in XAMPP
- [ ] Database imported successfully
- [ ] Java is installed
- [ ] Maven is installed
- [ ] Backend started (see "Started TourGuideApplication")
- [ ] Frontend opened in browser
- [ ] Can see the home page

**You're all set! Start exploring! 🎉**

