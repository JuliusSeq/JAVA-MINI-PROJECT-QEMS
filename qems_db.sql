-- QEMS Database Schema
-- Quality Education Management System
-- Version 2.0 Professional Edition

CREATE DATABASE IF NOT EXISTS qems_db;
USE qems_db;

-- Table: users
CREATE TABLE IF NOT EXISTS users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'FACULTY', 'STUDENT') NOT NULL,
    security_question VARCHAR(255),
    security_answer VARCHAR(255),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Table: students
CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    student_code VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    phone VARCHAR(20),
    department VARCHAR(100),
    semester VARCHAR(20),
    enrollment_year VARCHAR(10),
    profile_photo LONGBLOB,
    cgpa DECIMAL(3,2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Table: faculty
CREATE TABLE IF NOT EXISTS faculty (
    faculty_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    faculty_code VARCHAR(50) UNIQUE NOT NULL,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    phone VARCHAR(20),
    department VARCHAR(100),
    designation VARCHAR(100),
    qualification VARCHAR(100),
    specialization VARCHAR(150),
    profile_photo LONGBLOB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Table: courses
CREATE TABLE IF NOT EXISTS courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_code VARCHAR(50) UNIQUE NOT NULL,
    course_name VARCHAR(200) NOT NULL,
    description TEXT,
    credits INT DEFAULT 3,
    department VARCHAR(100),
    semester VARCHAR(20),
    faculty_id INT,
    max_students INT DEFAULT 60,
    enrolled_students INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id) ON DELETE SET NULL
);

-- Table: enrollments
CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    enrollment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE', 'COMPLETED', 'DROPPED') DEFAULT 'ACTIVE',
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (student_id, course_id)
);

-- Table: performance
CREATE TABLE IF NOT EXISTS performance (
    performance_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    internal_marks DECIMAL(5,2) DEFAULT 0.00,
    external_marks DECIMAL(5,2) DEFAULT 0.00,
    total_marks DECIMAL(5,2) DEFAULT 0.00,
    grade VARCHAR(5),
    semester VARCHAR(20),
    remarks TEXT,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

-- Table: feedback
CREATE TABLE IF NOT EXISTS feedback (
    feedback_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    faculty_id INT,
    rating INT CHECK (rating BETWEEN 1 AND 5),
    comments TEXT,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id) ON DELETE CASCADE
);

-- Table: notifications
CREATE TABLE IF NOT EXISTS notifications (
    notification_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    title VARCHAR(200) NOT NULL,
    message TEXT NOT NULL,
    type ENUM('INFO', 'WARNING', 'SUCCESS', 'ERROR') DEFAULT 'INFO',
    is_read BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Table: activity_logs
CREATE TABLE IF NOT EXISTS activity_logs (
    log_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    activity_type VARCHAR(100),
    description TEXT,
    ip_address VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Table: registration_requests
CREATE TABLE IF NOT EXISTS registration_requests (
    request_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL,
    phone VARCHAR(20),
    role ENUM('STUDENT', 'FACULTY') NOT NULL,
    department VARCHAR(100),
    status ENUM('PENDING', 'APPROVED', 'REJECTED') DEFAULT 'PENDING',
    requested_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reviewed_at TIMESTAMP NULL,
    reviewed_by INT,
    FOREIGN KEY (reviewed_by) REFERENCES users(user_id) ON DELETE SET NULL
);

-- Table: attendance
CREATE TABLE IF NOT EXISTS attendance (
    attendance_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    attendance_date DATE NOT NULL,
    status ENUM('PRESENT', 'ABSENT', 'LATE') DEFAULT 'ABSENT',
    remarks VARCHAR(255),
    marked_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    FOREIGN KEY (marked_by) REFERENCES faculty(faculty_id) ON DELETE SET NULL
);

-- Insert Default Admin User
-- Password: Admin@123 (hashed)
INSERT INTO users (username, email, password, role, security_question, security_answer, is_active)
VALUES (
    'admin',
    'admin@qems.edu',
    'ZE1wuQP3f1c6k6zJqKpUAi9sN2tqsNlPGKi+w0qiQvg=',
    'ADMIN',
    'What is your favorite movie?',
    'ZE1wuQP3f1c6k6zJqKpUAi9sN2tqsNlPGKi+w0qiQvg=',
    TRUE
);

-- Sample Students
INSERT INTO students (user_id, student_code, full_name, email, phone, department, semester, enrollment_year, cgpa)
VALUES 
(NULL, 'STU00001', 'John Smith', 'john.smith@student.qems.edu', '1234567890', 'Computer Science', '1', '2024', 0.00),
(NULL, 'STU00002', 'Emma Johnson', 'emma.johnson@student.qems.edu', '1234567891', 'Information Technology', '1', '2024', 0.00),
(NULL, 'STU00003', 'Michael Brown', 'michael.brown@student.qems.edu', '1234567892', 'Electronics', '2', '2023', 8.5);

-- Sample Faculty
INSERT INTO faculty (user_id, faculty_code, full_name, email, phone, department, designation, qualification, specialization)
VALUES 
(NULL, 'FAC00001', 'Dr. Sarah Wilson', 'sarah.wilson@faculty.qems.edu', '9876543210', 'Computer Science', 'Professor', 'Ph.D', 'Artificial Intelligence'),
(NULL, 'FAC00002', 'Prof. David Lee', 'david.lee@faculty.qems.edu', '9876543211', 'Information Technology', 'Associate Professor', 'M.Tech', 'Data Science'),
(NULL, 'FAC00003', 'Dr. Emily Davis', 'emily.davis@faculty.qems.edu', '9876543212', 'Electronics', 'Assistant Professor', 'Ph.D', 'VLSI Design');

-- Sample Courses
INSERT INTO courses (course_code, course_name, description, credits, department, semester, faculty_id, max_students)
VALUES 
('CS101', 'Introduction to Programming', 'Basic programming concepts using Python', 4, 'Computer Science', '1', 1, 60),
('CS201', 'Data Structures and Algorithms', 'Fundamental data structures and algorithms', 4, 'Computer Science', '2', 1, 50),
('IT101', 'Database Management Systems', 'Introduction to DBMS and SQL', 4, 'Information Technology', '1', 2, 55),
('EC101', 'Digital Electronics', 'Basics of digital circuits and logic gates', 3, 'Electronics', '1', 3, 50);

-- Sample Enrollments
INSERT INTO enrollments (student_id, course_id, status)
VALUES 
(1, 1, 'ACTIVE'),
(1, 3, 'ACTIVE'),
(2, 1, 'ACTIVE'),
(2, 3, 'ACTIVE'),
(3, 2, 'COMPLETED'),
(3, 4, 'ACTIVE');

-- Sample Performance Records
INSERT INTO performance (student_id, course_id, internal_marks, external_marks, total_marks, grade, semester)
VALUES 
(3, 2, 38.50, 56.00, 94.50, 'A+', '2');

-- Sample Feedback
INSERT INTO feedback (student_id, course_id, faculty_id, rating, comments)
VALUES 
(3, 2, 1, 5, 'Excellent teaching! Very clear explanations.');

-- Create indexes for better performance
CREATE INDEX idx_students_email ON students(email);
CREATE INDEX idx_faculty_email ON faculty(email);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_courses_code ON courses(course_code);
CREATE INDEX idx_enrollments_student ON enrollments(student_id);
CREATE INDEX idx_enrollments_course ON enrollments(course_id);
CREATE INDEX idx_performance_student ON performance(student_id);
CREATE INDEX idx_feedback_course ON feedback(course_id);
CREATE INDEX idx_activity_logs_user ON activity_logs(user_id);

-- Views for easy data access

-- View: Student Performance Summary
CREATE OR REPLACE VIEW v_student_performance AS
SELECT 
    s.student_id,
    s.student_code,
    s.full_name AS student_name,
    c.course_code,
    c.course_name,
    p.internal_marks,
    p.external_marks,
    p.total_marks,
    p.grade,
    p.semester
FROM students s
JOIN performance p ON s.student_id = p.student_id
JOIN courses c ON p.course_id = c.course_id;

-- View: Course Enrollment Details
CREATE OR REPLACE VIEW v_course_enrollments AS
SELECT 
    c.course_id,
    c.course_code,
    c.course_name,
    c.department,
    f.full_name AS faculty_name,
    COUNT(e.enrollment_id) AS enrolled_count,
    c.max_students
FROM courses c
LEFT JOIN faculty f ON c.faculty_id = f.faculty_id
LEFT JOIN enrollments e ON c.course_id = e.course_id AND e.status = 'ACTIVE'
GROUP BY c.course_id;

-- View: Faculty Course Load
CREATE OR REPLACE VIEW v_faculty_workload AS
SELECT 
    f.faculty_id,
    f.faculty_code,
    f.full_name AS faculty_name,
    f.department,
    COUNT(c.course_id) AS courses_assigned,
    SUM(c.credits) AS total_credits
FROM faculty f
LEFT JOIN courses c ON f.faculty_id = c.faculty_id
GROUP BY f.faculty_id;

COMMIT;
