package main;

import controllers.*;
import models.*;
import utils.UIUtils;

import javax.swing.*;
import java.awt.*;

/**
 * Faculty Dashboard
 */
public class FacultyDashboard extends JFrame {
    
    private User currentUser;
    private Faculty currentFaculty;
    private FacultyController facultyController;
    
    public FacultyDashboard(User user) {
        this.currentUser = user;
        this.facultyController = new FacultyController();
        this.currentFaculty = facultyController.getFacultyByUserId(user.getUserId());
        
        initComponents();
    }
    
    private void initComponents() {
        setTitle("QEMS - Faculty Dashboard");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIUtils.LIGHT_COLOR);
        
        // Top Bar
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UIUtils.PRIMARY_COLOR);
        topBar.setPreferredSize(new Dimension(0, 70));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel titleLabel = new JLabel("Faculty Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("Welcome, " + currentFaculty.getFullName() + " ");
        userLabel.setFont(UIUtils.NORMAL_FONT);
        userLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = UIUtils.createStyledButton("Logout", UIUtils.DANGER_COLOR);
        logoutButton.setPreferredSize(new Dimension(100, 35));
        logoutButton.addActionListener(e -> {
            if (UIUtils.showConfirmDialog(this, "Are you sure you want to logout?")) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        
        rightPanel.add(userLabel);
        rightPanel.add(logoutButton);
        
        topBar.add(titleLabel, BorderLayout.WEST);
        topBar.add(rightPanel, BorderLayout.EAST);
        
        // Content
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(UIUtils.LIGHT_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        // Profile Card
        JPanel profileCard = UIUtils.createCardPanel();
        profileCard.setLayout(new GridLayout(6, 2, 10, 10));
        profileCard.add(new JLabel("Faculty Code:"));
        profileCard.add(new JLabel(currentFaculty.getFacultyCode()));
        profileCard.add(new JLabel("Name:"));
        profileCard.add(new JLabel(currentFaculty.getFullName()));
        profileCard.add(new JLabel("Email:"));
        profileCard.add(new JLabel(currentFaculty.getEmail()));
        profileCard.add(new JLabel("Department:"));
        profileCard.add(new JLabel(currentFaculty.getDepartment()));
        profileCard.add(new JLabel("Designation:"));
        profileCard.add(new JLabel(currentFaculty.getDesignation()));
        profileCard.add(new JLabel("Qualification:"));
        profileCard.add(new JLabel(currentFaculty.getQualification()));
        
        contentPanel.add(profileCard);
        
        mainPanel.add(topBar, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
}
