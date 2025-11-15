package controllers;

import database.DatabaseConnection;
import models.Faculty;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Faculty Controller - DAO for Faculty operations
 */
public class FacultyController {
    private Connection connection;
    
    public FacultyController() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }
    
    // Add new faculty
    public boolean addFaculty(Faculty faculty) {
        String sql = "INSERT INTO faculty (user_id, faculty_code, full_name, email, phone, department, designation, qualification, specialization) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, faculty.getUserId());
            pstmt.setString(2, faculty.getFacultyCode());
            pstmt.setString(3, faculty.getFullName());
            pstmt.setString(4, faculty.getEmail());
            pstmt.setString(5, faculty.getPhone());
            pstmt.setString(6, faculty.getDepartment());
            pstmt.setString(7, faculty.getDesignation());
            pstmt.setString(8, faculty.getQualification());
            pstmt.setString(9, faculty.getSpecialization());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    faculty.setFacultyId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Update faculty
    public boolean updateFaculty(Faculty faculty) {
        String sql = "UPDATE faculty SET full_name = ?, phone = ?, department = ?, designation = ?, qualification = ?, specialization = ? WHERE faculty_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, faculty.getFullName());
            pstmt.setString(2, faculty.getPhone());
            pstmt.setString(3, faculty.getDepartment());
            pstmt.setString(4, faculty.getDesignation());
            pstmt.setString(5, faculty.getQualification());
            pstmt.setString(6, faculty.getSpecialization());
            pstmt.setInt(7, faculty.getFacultyId());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Delete faculty
    public boolean deleteFaculty(int facultyId) {
        String sql = "DELETE FROM faculty WHERE faculty_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, facultyId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    // Get faculty by ID
    public Faculty getFacultyById(int facultyId) {
        String sql = "SELECT * FROM faculty WHERE faculty_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, facultyId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFacultyFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get faculty by user ID
    public Faculty getFacultyByUserId(int userId) {
        String sql = "SELECT * FROM faculty WHERE user_id = ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractFacultyFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Get all faculty
    public List<Faculty> getAllFaculty() {
        List<Faculty> facultyList = new ArrayList<>();
        String sql = "SELECT * FROM faculty ORDER BY faculty_code";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                facultyList.add(extractFacultyFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return facultyList;
    }
    
    // Search faculty
    public List<Faculty> searchFaculty(String keyword) {
        List<Faculty> facultyList = new ArrayList<>();
        String sql = "SELECT * FROM faculty WHERE faculty_code LIKE ? OR full_name LIKE ? OR email LIKE ? OR department LIKE ?";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String searchTerm = "%" + keyword + "%";
            pstmt.setString(1, searchTerm);
            pstmt.setString(2, searchTerm);
            pstmt.setString(3, searchTerm);
            pstmt.setString(4, searchTerm);
            
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                facultyList.add(extractFacultyFromResultSet(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return facultyList;
    }
    
    // Generate unique faculty code
    public String generateFacultyCode() {
        String sql = "SELECT faculty_code FROM faculty ORDER BY faculty_id DESC LIMIT 1";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                String lastCode = rs.getString("faculty_code");
                int number = Integer.parseInt(lastCode.substring(3)) + 1;
                return String.format("FAC%05d", number);
            } else {
                return "FAC00001";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "FAC00001";
    }
    
    // Get total faculty count
    public int getTotalFaculty() {
        String sql = "SELECT COUNT(*) FROM faculty";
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
    
    // Helper method to extract Faculty from ResultSet
    private Faculty extractFacultyFromResultSet(ResultSet rs) throws SQLException {
        Faculty faculty = new Faculty();
        faculty.setFacultyId(rs.getInt("faculty_id"));
        faculty.setUserId(rs.getInt("user_id"));
        faculty.setFacultyCode(rs.getString("faculty_code"));
        faculty.setFullName(rs.getString("full_name"));
        faculty.setEmail(rs.getString("email"));
        faculty.setPhone(rs.getString("phone"));
        faculty.setDepartment(rs.getString("department"));
        faculty.setDesignation(rs.getString("designation"));
        faculty.setQualification(rs.getString("qualification"));
        faculty.setSpecialization(rs.getString("specialization"));
        return faculty;
    }
}
