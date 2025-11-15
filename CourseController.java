package controllers;

import database.DatabaseConnection;
import models.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Course Controller - DAO for Course operations
 */
public class CourseController {
    private Connection connection;
    
    public CourseController() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }
    
    // Add new course
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO courses (course_code, course_name, description, credits, department, semester, faculty_id, max_students) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, course.getCourseCode());
            pstmt.setString(2, course.getCourseName());
            pstmt.setString(3, course.getDescription());
            pstmt.setInt(4, course.getCredits());
            pstmt.setString(5, course.getDepartment());
            pstmt.setString(6, course.getSemester());
            pstmt.setInt(7, course.getFacultyId());
            pstmt.setInt(8, course.getMaxStudents());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    course.setCourseId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Update course
    public boolean updateCourse(Course course) {
        String sql = "UPDATE courses SET course_name = ?, description = ?, credits = ?, department = ?, semester = ?, faculty_id = ?, max_students = ? WHERE course_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, course.getCourseName());
            pstmt.setString(2, course.getDescription());
            pstmt.setInt(3, course.getCredits());
            pstmt.setString(4, course.getDepartment());
            pstmt.setString(5, course.getSemester());
            pstmt.setInt(6, course.getFacultyId());
            pstmt.setInt(7, course.getMaxStudents());
            pstmt.setInt(8, course.getCourseId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Delete course
    public boolean deleteCourse(int courseId) {
        String sql = "DELETE FROM courses WHERE course_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, courseId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get course by ID
    public Course getCourseById(int courseId) {
        String sql = "SELECT c.*, f.full_name as faculty_name FROM courses c LEFT JOIN faculty f ON c.faculty_id = f.faculty_id WHERE c.course_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, courseId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractCourseFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all courses
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.*, f.full_name as faculty_name FROM courses c LEFT JOIN faculty f ON c.faculty_id = f.faculty_id ORDER BY c.course_code";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                courses.add(extractCourseFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }
    
    // Get courses by faculty
    public List<Course> getCoursesByFaculty(int facultyId) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.*, f.full_name as faculty_name FROM courses c LEFT JOIN faculty f ON c.faculty_id = f.faculty_id WHERE c.faculty_id = ? ORDER BY c.course_code";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, facultyId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                courses.add(extractCourseFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }
    
    // Search courses
    public List<Course> searchCourses(String keyword) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT c.*, f.full_name as faculty_name FROM courses c LEFT JOIN faculty f ON c.faculty_id = f.faculty_id WHERE c.course_code LIKE ? OR c.course_name LIKE ? OR c.department LIKE ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchTerm = "%" + keyword + "%";
            pstmt.setString(1, searchTerm);
            pstmt.setString(2, searchTerm);
            pstmt.setString(3, searchTerm);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                courses.add(extractCourseFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }
    
    // Get total course count
    public int getTotalCourses() {
        String sql = "SELECT COUNT(*) FROM courses";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Helper method to extract Course from ResultSet
    private Course extractCourseFromResultSet(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setCourseId(rs.getInt("course_id"));
        course.setCourseCode(rs.getString("course_code"));
        course.setCourseName(rs.getString("course_name"));
        course.setDescription(rs.getString("description"));
        course.setCredits(rs.getInt("credits"));
        course.setDepartment(rs.getString("department"));
        course.setSemester(rs.getString("semester"));
        course.setFacultyId(rs.getInt("faculty_id"));
        course.setMaxStudents(rs.getInt("max_students"));
        
        try {
            course.setFacultyName(rs.getString("faculty_name"));
        } catch (SQLException e) {
            // Faculty name might not be in the query
        }
        
        return course;
    }
}
