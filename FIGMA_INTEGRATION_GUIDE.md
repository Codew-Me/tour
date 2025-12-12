# 🎨 Figma Integration Guide

## Overview

You have a working Tour Guide System with HTML/CSS frontend. To connect it with Figma designs or display interfaces, here are the best approaches:

---

## 🌐 Option 1: View Your Live Pages in Browser (BEST APPROACH)

Your system is **already running** and you can view all pages in your browser. This is the best way to see how your interfaces look.

### All Available Pages:

1. **Home Page (Public)**
   - File: `frontend/home.html`
   - URL: `file:///C:/xampp/htdocs/tour/frontend/home.html`

2. **Login Page**
   - File: `frontend/login.html`
   - URL: `file:///C:/xampp/htdocs/tour/frontend/login.html`

3. **Register Page**
   - File: `frontend/register.html`
   - URL: `file:///C:/xampp/htdocs/tour/frontend/register.html`

4. **About Page**
   - File: `frontend/about.html`
   - URL: `file:///C:/xampp/htdocs/tour/frontend/about.html`

5. **Contact Page**
   - File: `frontend/contact.html`
   - URL: `file:///C:/xampp/htdocs/tour/frontend/contact.html`

6. **User Dashboard** (requires login)
   - File: `frontend/user-dashboard.html`
   - Login as user first

7. **Admin Dashboard** (requires admin login)
   - File: `frontend/admin-dashboard.html`
   - Login: username `admin`, password `123`

### Quick Access:
Simply double-click any `.html` file in the `frontend` folder to open it in your browser!

---

## 🖼️ Option 2: Create Screenshots for Figma

If you want to import your current design into Figma:

1. Open each page in the browser
2. Press `F12` to open Developer Tools
3. Press `Ctrl+Shift+P` (Windows) or `Cmd+Shift+P` (Mac)
4. Type "Capture screenshot"
5. Choose "Capture full size screenshot"
6. Import the screenshot into Figma

---

## 🔗 Option 3: Use Figma Dev Mode with URLs

If you have Figma Dev Mode (Pro feature):

1. Create a Figma file for your designs
2. Add comments/annotations linking to your HTML files
3. Use the URL pattern:
   ```
   file:///C:/xampp/htdocs/tour/frontend/[page-name].html
   ```

---

## 🎨 Option 4: Export CSS Variables to Figma

Your system uses CSS variables that can be replicated in Figma:

### Color Palette:
```css
--primary-color: #2c3e50
--accent-color: #3498db
--secondary-color: #27ae60
--danger-color: #c0392b
--warning-color: #f39c12
--background: #f5f7fa
--card-bg: #ffffff
--text-primary: #2c3e50
--text-secondary: #7f8c8d
--border-color: #dfe6e9
```

**In Figma:**
1. Create a "Styles" library
2. Add these colors as color styles
3. Use them consistently across designs

### Typography:
```css
font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif
font-size: 15px
letter-spacing: -0.01em
```

### Shadows:
```css
--shadow-sm: 0 1px 3px 0 rgba(0, 0, 0, 0.08)
--shadow: 0 2px 8px 0 rgba(0, 0, 0, 0.1)
--shadow-lg: 0 4px 16px 0 rgba(0, 0, 0, 0.12)
```

---

## 🚀 Option 5: Use a Design-to-Code Tool (Advanced)

If you have Figma designs you want to implement:

### Tools that can help:
1. **Figma to Code plugins** (Anima, Figma to React, etc.)
2. **Manual implementation** - Use Figma specs and rebuild in HTML
3. **Design tokens** - Export Figma variables and convert to CSS

---

## 📱 Option 6: Responsive Design Testing

Your system is already responsive! Test different screen sizes:

**In Browser:**
1. Press `F12` (Developer Tools)
2. Click the device toolbar icon (top-left of DevTools)
3. Choose different device presets:
   - iPhone (375px)
   - iPad (768px)
   - Desktop (1920px)

**Screenshot each breakpoint for Figma:**
- Mobile (320-767px)
- Tablet (768-1023px)
- Desktop (1024px+)

---

## 🎯 Recommended Workflow

### For Designers:
1. ✅ Open live pages in browser to see current design
2. ✅ Take screenshots of all pages
3. ✅ Import into Figma as reference
4. ✅ Create improved designs in Figma
5. ✅ Export design tokens/CSS

### For Developers:
1. ✅ Use browser DevTools to inspect elements
2. ✅ Copy CSS values to match Figma designs
3. ✅ Update `styles.css` with new designs
4. ✅ Test responsiveness across devices

---

## 🔍 Current Design System

Your Tour Guide System currently has:

### Layout:
- ✅ Clean, modern interface
- ✅ Responsive grid system
- ✅ Card-based components
- ✅ Hero banners with images
- ✅ Professional color scheme

### Components:
- Navigation header with logo
- Auth forms (login/register)
- Tour cards
- Booking forms
- Dashboard layouts
- Footer
- Contact form

### Features:
- Dark gradient header
- Hover effects
- Smooth transitions
- Professional typography
- Consistent spacing

---

## 🛠️ Quick Commands to Open All Pages

You can use these commands in terminal to open specific pages:

```bash
# Home page
start frontend\home.html

# Login page
start frontend\login.html

# Register page
start frontend\register.html

# About page
start frontend\about.html

# Contact page
start frontend\contact.html
```

Or simply navigate to:
```
C:\xampp\htdocs\tour\frontend\
```

And double-click any `.html` file!

---

## 📋 Summary

**Your best bet:** Open the HTML files directly in your browser. They're already styled and functional!

**To connect with Figma:**
1. Take screenshots of current design
2. Import to Figma as reference
3. Create improved designs
4. Implement updates in `styles.css`

**Need specific help?** Let me know what you want to do:
- Update current design
- Match Figma designs exactly
- Create new components
- Improve responsiveness

---

**Your Tour Guide System is already beautiful! Just open the pages and see for yourself! 🎉**

