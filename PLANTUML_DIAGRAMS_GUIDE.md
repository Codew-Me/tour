# 📊 PlantUML Diagrams Guide - Tour Guide System

This document explains the Use Case, ER Diagram, and UI Sketches created in PlantUML format for the Tour Guide System.

---

## 📁 Files Created

1. **USE_CASE_DIAGRAM.puml** - Use case diagram showing system functionality
2. **ER_DIAGRAM.puml** - Entity Relationship diagram showing database structure
3. **UI_SKETCHES.puml** - UI wireframes and sketches of all pages

---

## 🎯 How to View the Diagrams

### Option 1: Using PlantUML Online Editor
1. Go to: http://www.plantuml.com/plantuml/uml/
2. Copy the contents of any `.puml` file
3. Paste into the editor
4. View the rendered diagram

### Option 2: Using VS Code Extension
1. Install "PlantUML" extension in VS Code
2. Open any `.puml` file
3. Press `Alt + D` (Windows) or `Option + D` (Mac) to preview
4. Or use Command Palette: "PlantUML: Preview Current Diagram"

### Option 3: Using IntelliJ IDEA
1. Install "PlantUML integration" plugin
2. Open any `.puml` file
3. Right-click → "Diagrams" → "Show Diagram"

### Option 4: Using Command Line
```bash
# Install PlantUML (requires Java)
# Download: https://plantuml.com/download

# Generate PNG
java -jar plantuml.jar USE_CASE_DIAGRAM.puml

# Generate SVG
java -jar plantuml.jar -tsvg USE_CASE_DIAGRAM.puml

# Generate all diagrams
java -jar plantuml.jar *.puml
```

---

## 📋 1. USE CASE DIAGRAM

### Overview
Shows all system functionalities organized by user roles (Actors).

### Actors (User Roles)
- **Visitor** - Unregistered user (public access)
- **Registered User** - Logged-in user with account
- **Administrator** - System admin with full access

### Use Cases by Package

#### Public Access (No Login Required)
- View Home Page
- Browse Tours
- View Tour Details
- View About Section
- Send Contact Message
- Register Account
- Login

#### User Functions (Requires Login)
- View User Dashboard
- Browse Available Tours
- Book Tour (includes selecting tour guide)
- View My Bookings
- Edit Booking
- Cancel Booking
- Update Profile
- Upload Profile Photo
- Logout

#### Admin Functions (Admin Only)
- View Admin Dashboard
- Create/Edit/Delete Tour
- Upload Tour Image
- Add/Edit/Delete Tour Guide
- Set Guide Status (Active/Inactive)
- View All Users / Delete User
- View All Bookings / View Booking Details / Delete Booking
- View Contact Messages / Mark as Replied / Delete Message
- Logout

### Relationships
- **<<include>>**: One use case requires another
  - Book Tour → Select Tour Guide
  - Create/Edit Tour → Upload Tour Image
  
- **<<extend>>**: Optional extension
  - Book Tour → View My Bookings (after booking)
  - Send Contact Message → View Contact Messages (admin side)

### Key Notes
- Users must be logged in to book tours
- Tour guide selection is required when booking
- Admins upload image files (not URLs)

---

## 🗄️ 2. ER DIAGRAM (Entity Relationship)

### Overview
Shows database structure, entities, attributes, and relationships.

### Entities (Tables)

#### 1. users
**Primary Key:** id  
**Purpose:** Stores all user accounts (regular users and admin)

**Key Attributes:**
- `username` (UNIQUE) - Login username
- `email` (UNIQUE) - User email
- `role` - USER or ADMIN
- `profile_image` - Profile photo path

**Relationships:**
- One-to-Many with `bookings` (a user can make multiple bookings)

#### 2. tours
**Primary Key:** id  
**Purpose:** Stores tour package information

**Key Attributes:**
- `title` - Tour name
- `destination` - Location
- `price` - Price per person
- `duration_days` - Length of tour
- `max_participants` - Capacity limit
- `image_path` - Tour image(s) path

**Relationships:**
- One-to-Many with `bookings` (a tour can have multiple bookings)

#### 3. tour_guides
**Primary Key:** id  
**Purpose:** Stores tour guide information

**Key Attributes:**
- `name` - Guide name
- `email` (UNIQUE) - Guide email
- `languages` - Languages spoken
- `experience_years` - Years of experience
- `specialization` - Area of expertise
- `status` - ACTIVE or INACTIVE

**Relationships:**
- One-to-Many with `bookings` (a guide can be assigned to multiple bookings)

#### 4. bookings
**Primary Key:** id  
**Purpose:** Stores tour booking records

**Key Attributes:**
- `tour_id` (FK) - References tours table
- `user_id` (FK) - References users table
- `tour_guide_id` (FK, optional) - References tour_guides table
- `number_of_people` - Group size
- `total_price` - Calculated price (tour price × people)
- `booking_date` - When booking was made
- `status` - CONFIRMED, PENDING, CANCELLED
- `special_requests` - Customer special requests

**Relationships:**
- Many-to-One with `users` (many bookings belong to one user)
- Many-to-One with `tours` (many bookings for one tour)
- Many-to-One with `tour_guides` (many bookings can have one guide)

#### 5. contact_messages
**Primary Key:** id  
**Purpose:** Stores contact form submissions

**Key Attributes:**
- `name` - Sender name
- `email` - Sender email
- `subject` - Message subject
- `message` - Message content
- `status` - NEW, READ, REPLIED
- `replied_at` - When admin replied

**Relationships:**
- None (standalone entity)

### Foreign Key Constraints
- `bookings.tour_id` → `tours.id` (ON DELETE CASCADE)
- `bookings.user_id` → `users.id` (ON DELETE CASCADE)
- `bookings.tour_guide_id` → `tour_guides.id` (ON DELETE SET NULL)

### Cardinality
- **users** (1) ←→ (Many) **bookings**
- **tours** (1) ←→ (Many) **bookings**
- **tour_guides** (1) ←→ (Many) **bookings**

---

## 🎨 3. UI SKETCHES

### Overview
Wireframe representations of all system pages and their layouts.

### Pages Included

#### 1. Home Page (Public)
**Access:** Public (no login required)

**Sections:**
- Header with navigation (Logo, Home, About, Contact, Register, Login)
- Hero Banner with image and call-to-action
- Features Section (4 feature cards)
- Tours Grid (4-column responsive grid)
- About Section
- Footer (Logo, Links, Contact, Newsletter, Social)

**Key Features:**
- Responsive grid layout
- Image-based tour cards
- Clear call-to-action buttons

#### 2. Login Page
**Access:** Public

**Components:**
- Standard header
- Login form card with:
  - Username field
  - Password field
  - Remember me checkbox
  - Login button
  - Links to register/forgot password

#### 3. Registration Page
**Access:** Public

**Components:**
- Standard header
- Registration form with:
  - Full name, username, email
  - Phone, password, confirm password
  - Address textarea
  - Register button
  - Link to login

#### 4. User Dashboard
**Access:** Requires user login

**Sections:**
- Header with user avatar
- Tab Navigation (Browse Tours, My Bookings, My Profile)

**Browse Tours Tab:**
- Grid of available tours
- Book Now button on each card
- Booking modal (hidden until clicked)

**My Bookings Tab:**
- Table showing all user bookings
- Columns: Tour Name, Guide, People, Date, Status, Actions
- Edit and Delete buttons for each booking

**My Profile Tab:**
- Profile photo with upload option
- Form to update personal information
- Save button

#### 5. Admin Dashboard
**Access:** Requires admin login

**Sections:**
- Header with admin avatar
- Tab Navigation (Tours, Guides, Users, Bookings, Messages)

**Tours Management:**
- Add New Tour button
- Table of all tours
- Edit/Delete actions
- Create/Edit Tour modal with image upload

**Tour Guides Management:**
- Add New Guide button
- Table of all guides
- Edit/Delete actions
- Status indicators

**Users Management:**
- Table of all registered users
- View/Delete actions
- Role indicators

**Bookings Management:**
- Table of all bookings (all users)
- View/Delete actions
- Complete booking details

**Messages Management:**
- Table of all contact messages
- Status indicators (NEW, READ, REPLIED)
- View/Reply/Delete actions

#### 6. Contact Page
**Access:** Public

**Components:**
- Standard header
- Contact form (Name, Email, Phone, Subject, Message)
- Contact information section
- Footer

### Responsive Layouts

**Desktop (>768px):**
- Multi-column layouts
- Full navigation visible
- Side-by-side content
- Large images and cards

**Tablet (768px-991px):**
- 2-column layouts
- Condensed spacing
- Stacked sections where needed
- Medium-sized elements

**Mobile (<768px):**
- Hamburger menu (collapsible navigation)
- Single-column layout
- Full-width buttons
- Stacked cards
- Touch-optimized tap targets (44px minimum)
- Hidden user name (shows avatar only)

---

## 🔄 System Flow Summary

1. **Visitor Journey:**
   ```
   Home Page → Browse Tours → Register → Login → User Dashboard
   ```

2. **User Journey:**
   ```
   Login → Browse Tours → Select Tour → Choose Guide → Book → 
   View Bookings → Edit/Cancel as needed
   ```

3. **Admin Journey:**
   ```
   Login → Admin Dashboard → Manage (Tours/Guides/Users/Bookings/Messages)
   ```

---

## 📝 Diagram Notes

### Use Case Diagram
- Shows **what** the system can do
- Organized by user roles
- Shows relationships between use cases

### ER Diagram
- Shows **how** data is structured
- Displays entities, attributes, and relationships
- Includes data types and constraints

### UI Sketches
- Shows **where** functionality appears
- Illustrates page layouts and components
- Includes responsive breakpoints

---

## 🛠️ Customization

To modify the diagrams:

1. **Edit Colors:**
   - Change `skinparam` values in PlantUML files
   - Use hex colors: `#RRGGBB`

2. **Add Details:**
   - Add more use cases as needed
   - Add attributes to ER entities
   - Add components to UI sketches

3. **Export Formats:**
   - PNG: `java -jar plantuml.jar diagram.puml`
   - SVG: `java -jar plantuml.jar -tsvg diagram.puml`
   - PDF: `java -jar plantuml.jar -tpdf diagram.puml`

---

## ✅ Checklist

- [x] Use Case Diagram created
- [x] ER Diagram created
- [x] UI Sketches created
- [x] All actors defined
- [x] All entities documented
- [x] All pages sketched
- [x] Relationships defined
- [x] Responsive layouts included
- [x] Documentation provided

---

## 📚 Additional Resources

- PlantUML Official Site: https://plantuml.com/
- PlantUML Language Reference: https://plantuml.com/guide
- PlantUML Examples: https://real-world-plantuml.com/

---

**All diagrams are ready to use and fully documented!** 🎉



