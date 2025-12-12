# Tour Guide System - Agile Project Plan

## 📋 Table of Contents
1. [Agile Methodology Overview](#agile-methodology-overview)
2. [Project Timeline & Milestones](#project-timeline--milestones)
3. [Sprint Breakdown](#sprint-breakdown)
4. [Task Distribution](#task-distribution)
5. [Team Roles & Responsibilities](#team-roles--responsibilities)
6. [Sprint Ceremonies](#sprint-ceremonies)

---

## 🎯 Agile Methodology Overview

### Framework: **Scrum**

**Sprint Duration:** 2 weeks (10 working days)

**Team Structure:**
- Product Owner (PO)
- Scrum Master (SM)
- Development Team (4-5 members)

**Key Principles:**
- **Iterative Development:** Work in 2-week sprints
- **Incremental Delivery:** Functional features after each sprint
- **Continuous Feedback:** Daily standups and sprint reviews
- **Adaptive Planning:** Adjust based on sprint retrospectives
- **Collaboration:** Cross-functional team working together

**Sprint Ceremonies:**
- **Sprint Planning:** First day of sprint (2 hours)
- **Daily Standup:** 15 minutes daily
- **Sprint Review:** Last day of sprint (1 hour)
- **Sprint Retrospective:** After review (30 minutes)

---

## 📅 Project Timeline & Milestones

### **Project Duration:** 16 Weeks (8 Sprints)

| Milestone | Sprint | Week | Deliverable | Status |
|-----------|--------|------|-------------|--------|
| **M1: Project Foundation** | Sprint 1 | Week 2 | Environment setup, Database schema | ✅ |
| **M2: Core Backend** | Sprint 2 | Week 4 | REST API for all entities | ✅ |
| **M3: Authentication** | Sprint 3 | Week 6 | User registration & login system | ✅ |
| **M4: Tour Management** | Sprint 4 | Week 8 | Tour CRUD with image upload | ✅ |
| **M5: Booking System** | Sprint 5 | Week 10 | Booking functionality with guide selection | ✅ |
| **M6: User Interfaces** | Sprint 6 | Week 12 | Admin & User dashboards | ✅ |
| **M7: Advanced Features** | Sprint 7 | Week 14 | Contact system, profile management | ✅ |
| **M8: Production Ready** | Sprint 8 | Week 16 | Testing, bug fixes, deployment | ✅ |

### **Gantt Chart Overview:**

```
Week:    1-2    3-4    5-6    7-8    9-10   11-12  13-14  15-16
        ┌──────┐┌──────┐┌──────┐┌──────┐┌──────┐┌──────┐┌──────┐┌──────┐
Sprint: │  S1  ││  S2  ││  S3  ││  S4  ││  S5  ││  S6  ││  S7  ││  S8  │
        └──────┘└──────┘└──────┘└──────┘└──────┘└──────┘└──────┘└──────┘
Milestone: M1    M2      M3      M4      M5      M6      M7      M8
```

---

## 🏃 Sprint Breakdown

### **Sprint 1: Project Foundation & Database Setup**
**Duration:** Weeks 1-2 (10 days)  
**Goal:** Establish project foundation and database structure

#### **Sprint Backlog:**

**Epic 1: Project Setup**
- [ ] Initialize Spring Boot project with Maven
- [ ] Configure project dependencies (JPA, MySQL, Lombok)
- [ ] Set up application.properties for database connection
- [ ] Create project folder structure
- [ ] Set up version control (Git repository)

**Epic 2: Database Design & Implementation**
- [ ] Design ER diagram (Chen notation)
- [ ] Create database schema (5 tables)
- [ ] Implement JPA entities (User, Tour, TourGuide, Booking, ContactMessage)
- [ ] Set up database relationships and foreign keys
- [ ] Create repositories for all entities
- [ ] Insert sample data for testing

**Epic 3: Development Environment**
- [ ] Set up XAMPP and MySQL
- [ ] Configure phpMyAdmin access
- [ ] Create database: `tour_guide_system`
- [ ] Set up IDE and development tools
- [ ] Configure CORS for frontend integration

#### **Sprint 1 Deliverables:**
✅ Spring Boot project initialized  
✅ Database schema created with 5 tables  
✅ All JPA entities and repositories implemented  
✅ Sample data inserted  
✅ Development environment ready

#### **Story Points:** 21 points

---

### **Sprint 2: Core Backend API Development**
**Duration:** Weeks 3-4 (10 days)  
**Goal:** Develop RESTful API endpoints for all core entities

#### **Sprint Backlog:**

**Epic 1: Tour API**
- [ ] Create TourController with CRUD operations
- [ ] Implement TourService business logic
- [ ] GET /api/tours (list all)
- [ ] GET /api/tours/{id} (get by ID)
- [ ] POST /api/tours (create)
- [ ] PUT /api/tours/{id} (update)
- [ ] DELETE /api/tours/{id} (delete)
- [ ] Error handling and validation

**Epic 2: Tour Guide API**
- [ ] Create TourGuideController
- [ ] Implement TourGuideService
- [ ] GET /api/tour-guides (list all)
- [ ] GET /api/tour-guides/active (active only)
- [ ] GET /api/tour-guides/{id}
- [ ] POST /api/tour-guides (create)
- [ ] PUT /api/tour-guides/{id} (update)
- [ ] DELETE /api/tour-guides/{id} (delete)

**Epic 3: Booking API**
- [ ] Create BookingController
- [ ] Implement BookingService
- [ ] POST /api/bookings (create)
- [ ] GET /api/bookings (list all)
- [ ] GET /api/bookings/{id}
- [ ] GET /api/bookings/tour/{tourId}
- [ ] GET /api/bookings/user/{userId}
- [ ] PUT /api/bookings/{id} (update)
- [ ] DELETE /api/bookings/{id} (delete)
- [ ] Price calculation logic

**Epic 4: Contact Message API**
- [ ] Create ContactMessageController
- [ ] Implement ContactMessageService
- [ ] POST /api/contact (submit message)
- [ ] GET /api/contact (list all)
- [ ] PUT /api/contact/{id}/reply (mark as replied)
- [ ] DELETE /api/contact/{id}

#### **Sprint 2 Deliverables:**
✅ All REST API endpoints implemented  
✅ Service layer with business logic  
✅ Error handling and HTTP status codes  
✅ API documentation started  
✅ Unit tests for services

#### **Story Points:** 34 points

---

### **Sprint 3: Authentication & User Management**
**Duration:** Weeks 5-6 (10 days)  
**Goal:** Implement user authentication and role-based access

#### **Sprint Backlog:**

**Epic 1: User Registration**
- [ ] Create UserController
- [ ] Implement UserService
- [ ] POST /api/auth/register endpoint
- [ ] User validation (username uniqueness, email format)
- [ ] Password hashing/encryption
- [ ] Default role assignment (USER)
- [ ] Registration response handling

**Epic 2: User Login**
- [ ] POST /api/auth/login endpoint
- [ ] Username/password authentication
- [ ] Session management design
- [ ] User data retrieval
- [ ] Password verification logic
- [ ] Error handling for invalid credentials

**Epic 3: User Management API**
- [ ] GET /api/users (list all - Admin only)
- [ ] GET /api/users/{id} (get by ID)
- [ ] PUT /api/users/{id} (update profile)
- [ ] DELETE /api/users/{id} (delete user)
- [ ] Role-based access control

**Epic 4: Frontend Authentication Pages**
- [ ] Create login.html page
- [ ] Create register.html page
- [ ] Login form with validation
- [ ] Registration form with validation
- [ ] Session storage implementation
- [ ] Redirect logic (user/admin dashboards)

#### **Sprint 3 Deliverables:**
✅ User registration system  
✅ Login authentication  
✅ Session management  
✅ Role-based access control  
✅ Login and registration pages  
✅ Default admin account created

#### **Story Points:** 29 points

---

### **Sprint 4: Tour Management System & Image Upload**
**Duration:** Weeks 7-8 (10 days)  
**Goal:** Complete tour management with file upload functionality

#### **Sprint Backlog:**

**Epic 1: Image Upload System**
- [ ] Create FileUploadController
- [ ] Implement file upload service
- [ ] POST /api/upload endpoint
- [ ] File validation (type, size)
- [ ] Unique file naming (UUID)
- [ ] File storage in uploads/ directory
- [ ] Image retrieval endpoint
- [ ] Error handling for upload failures

**Epic 2: Tour Management Frontend (Admin)**
- [ ] Tour list view in admin dashboard
- [ ] Create tour form with image upload
- [ ] Edit tour form
- [ ] Delete tour confirmation
- [ ] Image preview functionality
- [ ] Form validation

**Epic 3: Public Tour Display**
- [ ] Update home.html to display tours
- [ ] Tour card component
- [ ] Tour detail modal/page
- [ ] Image display and fallback
- [ ] Responsive tour grid layout

**Epic 4: Integration & Testing**
- [ ] Integrate image upload with tour creation
- [ ] Test file upload with various formats
- [ ] Test tour CRUD operations
- [ ] Image path storage in database

#### **Sprint 4 Deliverables:**
✅ Image upload system functional  
✅ Admin tour management interface  
✅ Public tour browsing  
✅ Image storage and retrieval  
✅ Tour CRUD fully operational

#### **Story Points:** 31 points

---

### **Sprint 5: Tour Guide & Booking System**
**Duration:** Weeks 9-10 (10 days)  
**Goal:** Implement tour guide management and booking functionality

#### **Sprint Backlog:**

**Epic 1: Tour Guide Management (Admin)**
- [ ] Tour guide list view
- [ ] Add tour guide form
- [ ] Edit tour guide form
- [ ] Delete tour guide functionality
- [ ] Status toggle (Active/Inactive)
- [ ] Guide profile display

**Epic 2: Booking System (User)**
- [ ] Booking form with tour selection
- [ ] Tour guide selection dropdown
- [ ] Number of people input
- [ ] Special requests text area
- [ ] Price calculation display
- [ ] Booking submission
- [ ] Booking confirmation

**Epic 3: Booking Management (User)**
- [ ] My Bookings list view
- [ ] Booking detail view
- [ ] Edit booking functionality
- [ ] Cancel booking functionality
- [ ] Booking status display

**Epic 4: Booking Management (Admin)**
- [ ] All bookings overview
- [ ] Booking details view
- [ ] Delete booking functionality
- [ ] Booking status management

#### **Sprint 5 Deliverables:**
✅ Tour guide management complete  
✅ User booking functionality  
✅ Booking management interfaces  
✅ Tour guide selection in bookings  
✅ Price calculation working

#### **Story Points:** 36 points

---

### **Sprint 6: User & Admin Dashboards**
**Duration:** Weeks 11-12 (10 days)  
**Goal:** Complete user and admin dashboard interfaces

#### **Sprint Backlog:**

**Epic 1: User Dashboard**
- [ ] Dashboard layout and navigation
- [ ] Browse Tours tab
- [ ] My Bookings tab
- [ ] My Profile tab
- [ ] Dashboard statistics
- [ ] Responsive design

**Epic 2: Admin Dashboard**
- [ ] Dashboard layout and navigation
- [ ] Tour Management tab
- [ ] Tour Guide Management tab
- [ ] User Management tab
- [ ] Booking Management tab
- [ ] Contact Messages tab
- [ ] Dashboard statistics and overview

**Epic 3: Profile Management**
- [ ] User profile view
- [ ] Profile edit form
- [ ] Profile image upload
- [ ] Update profile functionality
- [ ] Password change (if needed)

**Epic 4: UI/UX Enhancement**
- [ ] Responsive design for all pages
- [ ] Loading states and animations
- [ ] Error message display
- [ ] Success notifications
- [ ] Form validation feedback

#### **Sprint 6 Deliverables:**
✅ Complete user dashboard  
✅ Complete admin dashboard  
✅ Profile management  
✅ Responsive UI design  
✅ Navigation and routing

#### **Story Points:** 28 points

---

### **Sprint 7: Advanced Features & Contact System**
**Duration:** Weeks 13-14 (10 days)  
**Goal:** Implement contact system and additional features

#### **Sprint Backlog:**

**Epic 1: Contact Message System**
- [ ] Public contact form page
- [ ] Contact form submission
- [ ] Message validation
- [ ] Admin message list view
- [ ] Mark as read/replied functionality
- [ ] Delete message functionality
- [ ] Message status tracking

**Epic 2: Home Page Enhancement**
- [ ] Hero banner section
- [ ] Features section
- [ ] About section
- [ ] Tour showcase section
- [ ] Footer with navigation
- [ ] Call-to-action buttons

**Epic 3: Additional Features**
- [ ] Search functionality (if needed)
- [ ] Filter tours by destination
- [ ] Booking status filtering
- [ ] User-friendly error pages
- [ ] 404 page handling

**Epic 4: Integration & Polish**
- [ ] Integrate all components
- [ ] Test all user flows
- [ ] Fix minor UI issues
- [ ] Performance optimization
- [ ] Code cleanup and documentation

#### **Sprint 7 Deliverables:**
✅ Contact system functional  
✅ Enhanced home page  
✅ Additional features implemented  
✅ System integration complete  
✅ UI polish and optimization

#### **Story Points:** 25 points

---

### **Sprint 8: Testing, Bug Fixes & Deployment**
**Duration:** Weeks 15-16 (10 days)  
**Goal:** Comprehensive testing, bug fixes, and production deployment

#### **Sprint Backlog:**

**Epic 1: Testing**
- [ ] Unit tests for all services
- [ ] Integration tests for APIs
- [ ] Frontend testing (user flows)
- [ ] Cross-browser testing
- [ ] Mobile responsiveness testing
- [ ] Security testing
- [ ] Performance testing

**Epic 2: Bug Fixes**
- [ ] Identify and log all bugs
- [ ] Prioritize bug fixes
- [ ] Fix critical bugs
- [ ] Fix high-priority bugs
- [ ] Fix medium-priority bugs
- [ ] Regression testing

**Epic 3: Documentation**
- [ ] API documentation completion
- [ ] User manual
- [ ] Admin guide
- [ ] Deployment guide
- [ ] Code documentation
- [ ] README updates

**Epic 4: Deployment Preparation**
- [ ] Production environment setup
- [ ] Database migration scripts
- [ ] Environment configuration
- [ ] Deployment checklist
- [ ] Production testing
- [ ] Go-live preparation

#### **Sprint 8 Deliverables:**
✅ All tests passing  
✅ All critical bugs fixed  
✅ Complete documentation  
✅ Production deployment  
✅ System ready for launch

#### **Story Points:** 22 points

---

## 👥 Task Distribution

### **Team Structure:**

#### **Backend Developer 1 (Lead)**
**Responsibilities:**
- Spring Boot architecture
- Database design and implementation
- API endpoint development
- Service layer logic
- Code review

**Task Allocation:**
- Sprint 1: Database schema, JPA entities
- Sprint 2: Tour & TourGuide APIs
- Sprint 3: Authentication API
- Sprint 4: File upload system
- Sprint 5: Booking API enhancements
- Sprint 6: API integration testing
- Sprint 7: API optimization
- Sprint 8: Backend testing & deployment

**Estimated Hours:** ~320 hours

---

#### **Backend Developer 2**
**Responsibilities:**
- Booking system API
- Contact message API
- User management API
- Business logic implementation
- Error handling

**Task Allocation:**
- Sprint 1: Repository setup, sample data
- Sprint 2: Booking & Contact APIs
- Sprint 3: User management API
- Sprint 4: API integration
- Sprint 5: Booking logic enhancements
- Sprint 6: API documentation
- Sprint 7: Advanced API features
- Sprint 8: Backend testing

**Estimated Hours:** ~280 hours

---

#### **Frontend Developer 1 (Lead)**
**Responsibilities:**
- Admin dashboard development
- UI/UX design implementation
- JavaScript functionality
- Form validation
- Dashboard logic

**Task Allocation:**
- Sprint 1: Project setup, HTML structure
- Sprint 2: Basic UI components
- Sprint 3: Login/Register pages
- Sprint 4: Admin tour management UI
- Sprint 5: Admin guide management UI
- Sprint 6: Admin dashboard completion
- Sprint 7: UI enhancements
- Sprint 8: Frontend testing & polish

**Estimated Hours:** ~300 hours

---

#### **Frontend Developer 2**
**Responsibilities:**
- User dashboard development
- Public pages (home, contact)
- Booking interface
- Profile management
- Responsive design

**Task Allocation:**
- Sprint 1: CSS framework setup
- Sprint 2: Home page layout
- Sprint 3: Registration UI
- Sprint 4: Tour browsing UI
- Sprint 5: Booking interface
- Sprint 6: User dashboard
- Sprint 7: Contact page & home enhancement
- Sprint 8: Frontend testing & responsive fixes

**Estimated Hours:** ~280 hours

---

#### **Full-Stack Developer / QA**
**Responsibilities:**
- Integration testing
- End-to-end testing
- Bug identification
- Documentation
- Deployment support

**Task Allocation:**
- Sprint 1: Environment setup verification
- Sprint 2: API testing
- Sprint 3: Authentication testing
- Sprint 4: Integration testing
- Sprint 5: User flow testing
- Sprint 6: Dashboard testing
- Sprint 7: Complete system testing
- Sprint 8: Comprehensive testing & deployment

**Estimated Hours:** ~240 hours

---

### **Task Distribution Summary:**

| Role | Sprint 1 | Sprint 2 | Sprint 3 | Sprint 4 | Sprint 5 | Sprint 6 | Sprint 7 | Sprint 8 | Total |
|------|----------|----------|----------|----------|----------|----------|----------|----------|-------|
| Backend Dev 1 | 40h | 45h | 40h | 45h | 40h | 35h | 30h | 45h | 320h |
| Backend Dev 2 | 35h | 40h | 35h | 35h | 40h | 30h | 30h | 35h | 280h |
| Frontend Dev 1 | 30h | 35h | 40h | 45h | 40h | 45h | 35h | 30h | 300h |
| Frontend Dev 2 | 30h | 35h | 40h | 40h | 40h | 40h | 35h | 30h | 280h |
| Full-Stack/QA | 25h | 30h | 30h | 30h | 35h | 30h | 30h | 30h | 240h |
| **Total** | **160h** | **185h** | **185h** | **195h** | **195h** | **180h** | **160h** | **170h** | **1,420h** |

---

## 🎯 Team Roles & Responsibilities

### **Product Owner (PO)**
**Responsibilities:**
- Define product vision and roadmap
- Prioritize sprint backlog
- Accept/reject user stories
- Communicate with stakeholders
- Ensure business value delivery

**Key Activities:**
- Sprint planning participation
- Daily standup attendance (as needed)
- Sprint review demonstrations
- Backlog refinement

---

### **Scrum Master (SM)**
**Responsibilities:**
- Facilitate sprint ceremonies
- Remove impediments
- Protect team from distractions
- Ensure Scrum process adherence
- Coach team on Agile practices

**Key Activities:**
- Sprint planning facilitation
- Daily standup facilitation
- Sprint review organization
- Retrospective facilitation
- Impediment tracking

---

### **Development Team**
**Responsibilities:**
- Estimate user stories
- Implement sprint backlog items
- Write code and tests
- Participate in code reviews
- Attend all sprint ceremonies
- Self-organize and collaborate

**Key Activities:**
- Daily standup participation
- Sprint planning contribution
- Sprint review demonstration
- Retrospective contribution
- Continuous improvement

---

## 📊 Sprint Ceremonies

### **Sprint Planning (2 hours)**
**When:** First day of sprint, 9:00 AM - 11:00 AM

**Agenda:**
1. Product Owner presents sprint goal
2. Review sprint backlog items
3. Team estimates story points
4. Break down tasks
5. Assign tasks to team members
6. Define sprint goal and definition of done

**Output:**
- Sprint backlog with assigned tasks
- Sprint goal
- Task distribution

---

### **Daily Standup (15 minutes)**
**When:** Every day at 9:00 AM

**Agenda:**
1. What did I complete yesterday?
2. What will I work on today?
3. Are there any impediments?

**Format:**
- Round-robin format
- Focus on blockers
- Update task board

---

### **Sprint Review (1 hour)**
**When:** Last day of sprint, 2:00 PM - 3:00 PM

**Agenda:**
1. Demo completed features
2. Show working software
3. Gather stakeholder feedback
4. Update product backlog
5. Discuss next sprint priorities

**Output:**
- Feature demonstrations
- Stakeholder feedback
- Updated product backlog

---

### **Sprint Retrospective (30 minutes)**
**When:** After sprint review, 3:00 PM - 3:30 PM

**Agenda:**
1. What went well?
2. What could be improved?
3. Action items for next sprint

**Format:**
- Start/Stop/Continue format
- Action item assignment
- Team commitment to improvements

**Output:**
- Retrospective notes
- Action items list
- Process improvements

---

## 📈 Velocity Tracking

### **Story Points per Sprint:**

| Sprint | Planned Points | Completed Points | Velocity |
|--------|---------------|------------------|----------|
| Sprint 1 | 21 | 21 | 100% |
| Sprint 2 | 34 | 34 | 100% |
| Sprint 3 | 29 | 29 | 100% |
| Sprint 4 | 31 | 31 | 100% |
| Sprint 5 | 36 | 36 | 100% |
| Sprint 6 | 28 | 28 | 100% |
| Sprint 7 | 25 | 25 | 100% |
| Sprint 8 | 22 | 22 | 100% |
| **Total** | **226** | **226** | **100%** |

### **Average Velocity:** 28.25 points per sprint

---

## 🎯 Definition of Done

A user story is considered "Done" when:

1. ✅ Code written and reviewed
2. ✅ Unit tests written and passing
3. ✅ Integration tests passing
4. ✅ Code merged to main branch
5. ✅ Feature tested manually
6. ✅ Documentation updated
7. ✅ No critical bugs
8. ✅ Product Owner acceptance
9. ✅ Deployed to staging environment

---

## 📝 Sprint Summary Template

### **Sprint X Summary**

**Sprint Goal:** [Goal statement]

**Completed Stories:**
- Story 1: [Description] - [Story Points]
- Story 2: [Description] - [Story Points]
- ...

**Key Achievements:**
- Achievement 1
- Achievement 2
- ...

**Challenges Faced:**
- Challenge 1
- Challenge 2
- ...

**Lessons Learned:**
- Lesson 1
- Lesson 2
- ...

**Next Sprint Focus:**
- Focus area 1
- Focus area 2
- ...

---

## 🚀 Risk Management

### **Identified Risks:**

| Risk | Impact | Probability | Mitigation |
|------|--------|-------------|------------|
| Scope creep | High | Medium | Strict backlog prioritization |
| Technical debt | Medium | Medium | Code review and refactoring time |
| Team member unavailability | High | Low | Knowledge sharing, documentation |
| Integration issues | Medium | Medium | Early integration testing |
| Performance issues | Medium | Low | Performance testing in Sprint 8 |

---

## 📊 Metrics & KPIs

### **Sprint Metrics:**
- **Velocity:** 28.25 points/sprint
- **Sprint Goal Achievement:** 100%
- **Bug Rate:** Tracked per sprint
- **Code Coverage:** Target 80%+
- **Team Satisfaction:** Survey after each sprint

### **Project Metrics:**
- **On-time Delivery:** 100%
- **Scope Completion:** 100%
- **Budget Adherence:** Within limits
- **Quality Metrics:** Low bug rate, high test coverage

---

**Document Version:** 1.0  
**Last Updated:** 2025  
**Project:** Tour Guide Booking System  
**Methodology:** Scrum (Agile)

