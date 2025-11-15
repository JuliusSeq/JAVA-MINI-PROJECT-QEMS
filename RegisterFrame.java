package main;

import controllers.UserController;
import controllers.StudentController;
import controllers.FacultyController;
import models.User;
import models.Student;
import models.Faculty;
import utils.UIUtils;
import utils.ValidationUtils;
import utils.PasswordUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Registration Frame - New user registration
 */
public class RegisterFrame extends JFrame {
    
    private JTextField usernameField, emailField, phoneField, fullNameField;
    private JPasswordField passwordField, confirmPasswordField;
    private JComboBox<String> roleComboBox, departmentComboBox;
    private JComboBox<String> securityQuestionComboBox;
    private JTextField securityAnswerField;
    private JLabel passwordStrengthLabel;
    
    private UserController userController;
    private StudentController studentController;
    private FacultyController facultyController;
    
    public RegisterFrame() {
        userController = new UserController();
        studentController = new StudentController();
        facultyController = new FacultyController();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("QEMS - Registration");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel with gradient
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, UIUtils.PRIMARY_COLOR, w, h, UIUtils.SECONDARY_COLOR);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Registration Panel
        JPanel regPanel = new JPanel();
        regPanel.setBackground(Color.WHITE);
        regPanel.setPreferredSize(new Dimension(550, 680));
        regPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(20, 40, 20, 40)
        ));
        
        JScrollPane scrollPane = new JScrollPane(regPanel);
        scrollPane.setPreferredSize(new Dimension(570, 680));
        scrollPane.setBorder(null);
        
        regPanel.setLayout(new BoxLayout(regPanel, BoxLayout.Y_AXIS));
        
        // Title
        JLabel titleLabel = new JLabel("Create New Account", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(UIUtils.PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        regPanel.add(titleLabel);
        regPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Role Selection
        addFieldToPanel(regPanel, "Select Role *");
        String[] roles = {"STUDENT", "FACULTY"};
        roleComboBox = UIUtils.createStyledComboBox(roles);
        roleComboBox.setMaximumSize(new Dimension(470, 40));
        roleComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(roleComboBox);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Full Name
        addFieldToPanel(regPanel, "Full Name *");
        fullNameField = UIUtils.createStyledTextField(20);
        fullNameField.setMaximumSize(new Dimension(470, 40));
        fullNameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(fullNameField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Username
        addFieldToPanel(regPanel, "Username *");
        usernameField = UIUtils.createStyledTextField(20);
        usernameField.setMaximumSize(new Dimension(470, 40));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(usernameField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Email
        addFieldToPanel(regPanel, "Email Address *");
        emailField = UIUtils.createStyledTextField(20);
        emailField.setMaximumSize(new Dimension(470, 40));
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(emailField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Phone
        addFieldToPanel(regPanel, "Phone Number *");
        phoneField = UIUtils.createStyledTextField(20);
        phoneField.setMaximumSize(new Dimension(470, 40));
        phoneField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(phoneField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Department
        addFieldToPanel(regPanel, "Department *");
        String[] departments = {"Computer Science", "Information Technology", "Electronics", "Mechanical", "Civil", "Electrical"};
        departmentComboBox = UIUtils.createStyledComboBox(departments);
        departmentComboBox.setMaximumSize(new Dimension(470, 40));
        departmentComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(departmentComboBox);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Password
        addFieldToPanel(regPanel, "Password *");
        passwordField = UIUtils.createStyledPasswordField(20);
        passwordField.setMaximumSize(new Dimension(470, 40));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                updatePasswordStrength();
            }
        });
        regPanel.add(passwordField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        
        // Password Strength Indicator
        passwordStrengthLabel = new JLabel("Password Strength: ");
        passwordStrengthLabel.setFont(UIUtils.SMALL_FONT);
        passwordStrengthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(passwordStrengthLabel);
        regPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Confirm Password
        addFieldToPanel(regPanel, "Confirm Password *");
        confirmPasswordField = UIUtils.createStyledPasswordField(20);
        confirmPasswordField.setMaximumSize(new Dimension(470, 40));
        confirmPasswordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(confirmPasswordField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Security Question
        addFieldToPanel(regPanel, "Security Question *");
        String[] questions = {
            "What is your mother's maiden name?",
            "What was the name of your first pet?",
            "What city were you born in?",
            "What is your favorite movie?",
            "What was your childhood nickname?"
        };
        securityQuestionComboBox = UIUtils.createStyledComboBox(questions);
        securityQuestionComboBox.setMaximumSize(new Dimension(470, 40));
        securityQuestionComboBox.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(securityQuestionComboBox);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Security Answer
        addFieldToPanel(regPanel, "Security Answer *");
        securityAnswerField = UIUtils.createStyledTextField(20);
        securityAnswerField.setMaximumSize(new Dimension(470, 40));
        securityAnswerField.setAlignmentX(Component.LEFT_ALIGNMENT);
        regPanel.add(securityAnswerField);
        regPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Register Button
        JButton registerButton = UIUtils.createStyledButton("Register", UIUtils.SUCCESS_COLOR);
        registerButton.setMaximumSize(new Dimension(470, 45));
        registerButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerButton.addActionListener(e -> handleRegistration());
        regPanel.add(registerButton);
        regPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Login Link
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        loginPanel.setMaximumSize(new Dimension(470, 30));
        loginPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginPanel.setBackground(Color.WHITE);
        
        JLabel haveAccountLabel = new JLabel("Already have an account?");
        haveAccountLabel.setFont(UIUtils.NORMAL_FONT);
        
        JLabel loginLabel = new JLabel("<html><u>Login Here</u></html>");
        loginLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginLabel.setForeground(UIUtils.PRIMARY_COLOR);
        loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                dispose();
                new LoginFrame().setVisible(true);
            }
        });
        
        loginPanel.add(haveAccountLabel);
        loginPanel.add(loginLabel);
        regPanel.add(loginPanel);
        
        mainPanel.add(scrollPane);
        add(mainPanel);
    }
    
    private void addFieldToPanel(JPanel panel, String labelText) {
        JLabel label = new JLabel(labelText);
        label.setFont(UIUtils.NORMAL_FONT);
        label.setForeground(UIUtils.TEXT_COLOR);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
    }
    
    private void updatePasswordStrength() {
        String password = new String(passwordField.getPassword());
        String strength = PasswordUtils.getPasswordStrengthText(password);
        Color color;
        
        switch (strength) {
            case "Strong":
                color = UIUtils.SUCCESS_COLOR;
                break;
            case "Medium":
                color = UIUtils.WARNING_COLOR;
                break;
            default:
                color = UIUtils.DANGER_COLOR;
        }
        
        passwordStrengthLabel.setText("Password Strength: " + strength);
        passwordStrengthLabel.setForeground(color);
    }
    
    private void handleRegistration() {
        // Get values
        String role = (String) roleComboBox.getSelectedItem();
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String department = (String) departmentComboBox.getSelectedItem();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String securityQuestion = (String) securityQuestionComboBox.getSelectedItem();
        String securityAnswer = securityAnswerField.getText().trim();
        
        // Validation
        if (!ValidationUtils.isNotEmpty(fullName)) {
            UIUtils.showErrorMessage(this, "Please enter your full name!");
            return;
        }
        
        if (!ValidationUtils.isNotEmpty(username)) {
            UIUtils.showErrorMessage(this, "Please enter a username!");
            return;
        }
        
        if (!ValidationUtils.isValidEmail(email)) {
            UIUtils.showErrorMessage(this, "Please enter a valid email address!");
            return;
        }
        
        if (userController.emailExists(email)) {
            UIUtils.showErrorMessage(this, "Email already registered!");
            return;
        }
        
        if (!ValidationUtils.isValidPhone(phone)) {
            UIUtils.showErrorMessage(this, "Please enter a valid phone number!");
            return;
        }
        
        if (PasswordUtils.checkPasswordStrength(password) == 0) {
            UIUtils.showErrorMessage(this, "Password is too weak! Use at least 8 characters with uppercase, lowercase, and numbers.");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            UIUtils.showErrorMessage(this, "Passwords do not match!");
            return;
        }
        
        if (!ValidationUtils.isNotEmpty(securityAnswer)) {
            UIUtils.showErrorMessage(this, "Please provide a security answer!");
            return;
        }
        
        // Register User
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole(role);
        user.setSecurityQuestion(securityQuestion);
        user.setSecurityAnswer(securityAnswer);
        
        if (userController.registerUser(user)) {
            // Create Student or Faculty record
            if (role.equals("STUDENT")) {
                Student student = new Student();
                student.setUserId(user.getUserId());
                student.setStudentCode(studentController.generateStudentCode());
                student.setFullName(fullName);
                student.setEmail(email);
                student.setPhone(phone);
                student.setDepartment(department);
                student.setSemester("1");
                student.setEnrollmentYear(String.valueOf(java.time.Year.now().getValue()));
                student.setCgpa(0.0);
                
                studentController.addStudent(student);
            } else if (role.equals("FACULTY")) {
                Faculty faculty = new Faculty();
                faculty.setUserId(user.getUserId());
                faculty.setFacultyCode(facultyController.generateFacultyCode());
                faculty.setFullName(fullName);
                faculty.setEmail(email);
                faculty.setPhone(phone);
                faculty.setDepartment(department);
                faculty.setDesignation("Assistant Professor");
                faculty.setQualification("M.Tech");
                faculty.setSpecialization(department);
                
                facultyController.addFaculty(faculty);
            }
            
            UIUtils.showSuccessMessage(this, "Registration successful! Please login to continue.");
            dispose();
            new LoginFrame().setVisible(true);
        } else {
            UIUtils.showErrorMessage(this, "Registration failed! Please try again.");
        }
    }
}
