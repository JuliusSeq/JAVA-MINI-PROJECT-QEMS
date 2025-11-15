package main;

import controllers.*;
import models.User;
import utils.UIUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

/**
 * Admin Dashboard - Main admin interface
 */
public class AdminDashboard extends JFrame {
    
    private User currentUser;
    private StudentController studentController;
    private FacultyController facultyController;
    private CourseController courseController;
    
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    public AdminDashboard(User user) {
        this.currentUser = user;
        this.studentController = new StudentController();
        this.facultyController = new FacultyController();
        this.courseController = new CourseController();
        
        initComponents();
    }
    
    private void initComponents() {
        setTitle("QEMS - Admin Dashboard");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UIUtils.LIGHT_COLOR);
        
        // Top Bar
        JPanel topBar = createTopBar();
        mainPanel.add(topBar, BorderLayout.NORTH);
        
        // Sidebar
        JPanel sidebar = createSidebar();
        mainPanel.add(sidebar, BorderLayout.WEST);
        
        // Content Area with CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(UIUtils.LIGHT_COLOR);
        
        // Add different panels
        contentPanel.add(createDashboardPanel(), "Dashboard");
        contentPanel.add(createStudentsPanel(), "Students");
        contentPanel.add(createFacultyPanel(), "Faculty");
        contentPanel.add(createCoursesPanel(), "Courses");
        contentPanel.add(createReportsPanel(), "Reports");
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(UIUtils.PRIMARY_COLOR);
        topBar.setPreferredSize(new Dimension(0, 70));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel titleLabel = new JLabel("QEMS - Admin Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setOpaque(false);
        
        JLabel userLabel = new JLabel("Welcome, " + currentUser.getUsername() + " ");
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
        
        return topBar;
    }
    
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(UIUtils.DARK_COLOR);
        sidebar.setPreferredSize(new Dimension(250, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        String[] menuItems = {"Dashboard", "Students", "Faculty", "Courses", "Reports"};
        String[] icons = {"📊", "👨‍🎓", "👨‍🏫", "📚", "📄"};
        
        for (int i = 0; i < menuItems.length; i++) {
            JButton menuButton = createMenuButton(icons[i] + "  " + menuItems[i], menuItems[i]);
            sidebar.add(menuButton);
        }
        
        return sidebar;
    }
    
    private JButton createMenuButton(String text, String panelName) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(UIUtils.DARK_COLOR);
        button.setMaximumSize(new Dimension(250, 50));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(UIUtils.PRIMARY_COLOR);
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(UIUtils.DARK_COLOR);
            }
        });
        
        button.addActionListener(e -> cardLayout.show(contentPanel, panelName));
        
        return button;
    }
    
    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(UIUtils.LIGHT_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Dashboard Overview");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Statistics Cards
        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        statsPanel.setBackground(UIUtils.LIGHT_COLOR);
        
        int totalStudents = studentController.getTotalStudents();
        int totalFaculty = facultyController.getTotalFaculty();
        int totalCourses = courseController.getTotalCourses();
        
        statsPanel.add(createStatCard("Total Students", String.valueOf(totalStudents), UIUtils.PRIMARY_COLOR));
        statsPanel.add(createStatCard("Total Faculty", String.valueOf(totalFaculty), UIUtils.SUCCESS_COLOR));
        statsPanel.add(createStatCard("Total Courses", String.valueOf(totalCourses), UIUtils.WARNING_COLOR));
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UIUtils.LIGHT_COLOR);
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(statsPanel, BorderLayout.CENTER);
        
        panel.add(topPanel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(30, 20, 30, 20)
        ));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        titleLabel.setForeground(UIUtils.TEXT_COLOR);
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        valueLabel.setForeground(color);
        
        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel createStudentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIUtils.LIGHT_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Student Management");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        
        JButton addButton = UIUtils.createStyledButton("Add Student", UIUtils.SUCCESS_COLOR);
        JButton editButton = UIUtils.createStyledButton("Edit", UIUtils.WARNING_COLOR);
        JButton deleteButton = UIUtils.createStyledButton("Delete", UIUtils.DANGER_COLOR);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(UIUtils.LIGHT_COLOR);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(UIUtils.LIGHT_COLOR);
        topPanel.add(titleLabel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);
        
        // Table
        String[] columns = {"ID", "Student Code", "Name", "Email", "Department", "Semester", "CGPA"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(UIUtils.NORMAL_FONT);
        table.setRowHeight(30);
        
        // Load data
        studentController.getAllStudents().forEach(student -> {
            model.addRow(new Object[]{
                student.getStudentId(),
                student.getStudentCode(),
                student.getFullName(),
                student.getEmail(),
                student.getDepartment(),
                student.getSemester(),
                student.getCgpa()
            });
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createFacultyPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIUtils.LIGHT_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Faculty Management");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private JPanel createCoursesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIUtils.LIGHT_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Course Management");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        
        return panel;
    }
    
    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UIUtils.LIGHT_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Reports & Analytics");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        
        return panel;
    }
}
