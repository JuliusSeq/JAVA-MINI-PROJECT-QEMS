# QEMS User Guide

## Table of Contents
1. [Getting Started](#getting-started)
2. [Login & Registration](#login--registration)
3. [Admin Module](#admin-module)
4. [Faculty Module](#faculty-module)
5. [Student Module](#student-module)
6. [Troubleshooting](#troubleshooting)

## Getting Started

### System Requirements
- Windows 7/10/11, macOS 10.12+, or Linux
- Java Runtime Environment (JRE) 8 or higher
- MySQL 8.0+ Server
- Minimum 2GB RAM
- 500MB free disk space

### First Time Setup
1. Install MySQL Server
2. Run the SQL script: `sql/qems_db.sql`
3. Configure database in: `resources/config/database.properties`
4. Launch application using `run.bat` (Windows) or `run.sh` (Linux/Mac)

## Login & Registration

### Registration
1. Click "Register Now" on login screen
2. Select your role (Student or Faculty)
3. Fill in all required fields
4. Choose a security question
5. Click "Register"

**Password Requirements:**
- Minimum 8 characters
- At least one uppercase letter
- At least one lowercase letter
- At least one number
- Special characters recommended

### Login
1. Enter your registered email
2. Enter your password
3. Click "Login"

**Default Admin Credentials:**
- Email: admin@qems.edu
- Password: Admin@123

### Forgot Password
1. Click "Forgot Password?" link
2. Enter your email
3. Answer security question
4. Set new password

## Admin Module

### Dashboard
- View total students, faculty, and courses
- Quick access to all modules

### Student Management
1. **Add Student**: Click "Add Student" button
2. **Edit Student**: Select student → Click "Edit"
3. **Delete Student**: Select student → Click "Delete"
4. **Search**: Use search bar to filter students

### Faculty Management
- Similar to student management
- Assign courses to faculty members

### Course Management
- Create new courses
- Assign faculty
- Set course capacity
- View enrollment statistics

### Reports
- Generate performance reports
- Export data to CSV/Excel
- View analytics and charts

## Faculty Module

### Dashboard
- View assigned courses
- Access student lists
- Check feedback ratings

### Course Management
- View course details
- Access enrolled students
- Download course materials

### Performance Management
1. Select course
2. Choose student
3. Enter internal and external marks
4. System auto-calculates grade
5. Save performance record

### Feedback
- View student feedback
- Check rating statistics
- Read comments

## Student Module

### Dashboard
- View personal profile
- Check CGPA
- See enrolled courses

### Course Enrollment
1. Browse available courses
2. View course details
3. Enroll in courses
4. Check enrollment status

### Performance
- View grades for all courses
- Check semester-wise performance
- Download performance report

### Feedback Submission
1. Select course
2. Rate from 1-5 stars
3. Write comments (optional)
4. Submit feedback

## Troubleshooting

### Cannot Login
- Check email and password spelling
- Ensure caps lock is off
- Try password reset

### Database Connection Error
- Verify MySQL server is running
- Check database credentials
- Ensure database exists

### Application Won't Start
- Check Java installation
- Verify JDBC driver in lib folder
- Review error messages

## Support
For additional help, contact: support@qems.edu
