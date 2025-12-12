# Database Setup Guide

## How to Set Up MySQL Database in phpMyAdmin

### Step 1: Import the SQL File in phpMyAdmin

1. **Open phpMyAdmin**
   - Go to `http://localhost/phpmyadmin`
   - Log in (usually username: `root`, password: empty)

2. **Create Database**
   - Click "New" in the left sidebar
   - Database name: `tour_guide_system`
   - Collation: `utf8mb4_unicode_ci`
   - Click "Create"

3. **Import SQL File**
   - Click on `tour_guide_system` database
   - Click "Import" tab at the top
   - Click "Choose File" and select: `database/tour_guide_system.sql`
   - Click "Go" button at the bottom

### Step 2: Verify Tables Are Created

After importing, you should see these tables:
- `users` - User accounts (admin, customers)
- `tours` - Tour packages
- `tour_guides` - Guide information
- `bookings` - Booking records
- `contact_messages` - Contact form messages

### Step 3: Configure Database Connection

**File: `src/main/resources/application.properties`**

```properties
# Database username (usually "root")
spring.datasource.username=root

# Database password (usually empty for XAMPP)
spring.datasource.password=
```

**IMPORTANT:** Make sure your MySQL password matches what you set in XAMPP!

### Step 4: Manage Data in phpMyAdmin

Now you have FULL control:
- ✅ Create/edit/delete tours
- ✅ Manage users
- ✅ View bookings
- ✅ Add sample data
- ✅ Export/backup data

**Hibernate will NOT auto-create or drop tables anymore.**

---

## Quick Reference

**Database Name:** `tour_guide_system`

**Default Admin Login:**
- Username: `admin`
- Password: `123`

**To reset admin password:**
```sql
UPDATE users SET password = '123' WHERE username = 'admin';
```

---

## Troubleshooting

**Problem:** Connection refused
- **Solution:** Make sure MySQL is running in XAMPP Control Panel

**Problem:** Access denied
- **Solution:** Check username/password in `application.properties`

**Problem:** Table doesn't exist
- **Solution:** Import the SQL file again in phpMyAdmin
