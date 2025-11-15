package main;

import controllers.UserController;
import models.User;
import utils.UIUtils;
import utils.ValidationUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Login Frame - User authentication screen
 */
public class LoginFrame extends JFrame {
    
    private JTextField emailField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeCheckBox;
    private JCheckBox showPasswordCheckBox;
    private UserController userController;
    
    public LoginFrame() {
        userController = new UserController();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("QEMS - Login");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, UIUtils.PRIMARY_COLOR, w, h, UIUtils.SECONDARY_COLOR);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new GridBagLayout());
        
        // Login Card Panel
        JPanel loginPanel = new JPanel();
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setPreferredSize(new Dimension(450, 550));
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)
        ));
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        
        // Logo and Title
        JLabel logoLabel = new JLabel("QEMS", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        logoLabel.setForeground(UIUtils.PRIMARY_COLOR);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("Quality Education Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(UIUtils.TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel welcomeLabel = new JLabel("Welcome Back!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(UIUtils.DARK_COLOR);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        loginPanel.add(logoLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        loginPanel.add(titleLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginPanel.add(welcomeLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Email Field
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(UIUtils.NORMAL_FONT);
        emailLabel.setForeground(UIUtils.TEXT_COLOR);
        emailLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        emailField = UIUtils.createStyledTextField(20);
        emailField.setMaximumSize(new Dimension(370, 40));
        emailField.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        loginPanel.add(emailLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        loginPanel.add(emailField);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Password Field
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(UIUtils.NORMAL_FONT);
        passwordLabel.setForeground(UIUtils.TEXT_COLOR);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BorderLayout());
        passwordPanel.setMaximumSize(new Dimension(370, 40));
        passwordPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordPanel.setBackground(Color.WHITE);
        
        passwordField = UIUtils.createStyledPasswordField(20);
        
        showPasswordCheckBox = new JCheckBox();
        showPasswordCheckBox.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        showPasswordCheckBox.setText("👁");
        showPasswordCheckBox.setToolTipText("Show/Hide Password");
        showPasswordCheckBox.setFocusPainted(false);
        showPasswordCheckBox.setBorderPainted(false);
        showPasswordCheckBox.setContentAreaFilled(false);
        showPasswordCheckBox.addActionListener(e -> {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('•');
            }
        });
        
        passwordPanel.add(passwordField, BorderLayout.CENTER);
        passwordPanel.add(showPasswordCheckBox, BorderLayout.EAST);
        
        loginPanel.add(passwordLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        loginPanel.add(passwordPanel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Remember Me & Forgot Password
        JPanel optionsPanel = new JPanel(new BorderLayout());
        optionsPanel.setMaximumSize(new Dimension(370, 30));
        optionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        optionsPanel.setBackground(Color.WHITE);
        
        rememberMeCheckBox = new JCheckBox("Remember Me");
        rememberMeCheckBox.setFont(UIUtils.SMALL_FONT);
        rememberMeCheckBox.setFocusPainted(false);
        rememberMeCheckBox.setBackground(Color.WHITE);
        
        JLabel forgotPasswordLabel = new JLabel("<html><u>Forgot Password?</u></html>");
        forgotPasswordLabel.setFont(UIUtils.SMALL_FONT);
        forgotPasswordLabel.setForeground(UIUtils.PRIMARY_COLOR);
        forgotPasswordLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        forgotPasswordLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                openForgotPasswordDialog();
            }
        });
        
        optionsPanel.add(rememberMeCheckBox, BorderLayout.WEST);
        optionsPanel.add(forgotPasswordLabel, BorderLayout.EAST);
        
        loginPanel.add(optionsPanel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        
        // Login Button
        JButton loginButton = UIUtils.createStyledButton("Login", UIUtils.PRIMARY_COLOR);
        loginButton.setMaximumSize(new Dimension(370, 45));
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        loginButton.addActionListener(e -> handleLogin());
        
        loginPanel.add(loginButton);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Register Link
        JPanel registerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        registerPanel.setMaximumSize(new Dimension(370, 30));
        registerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        registerPanel.setBackground(Color.WHITE);
        
        JLabel noAccountLabel = new JLabel("Don't have an account?");
        noAccountLabel.setFont(UIUtils.NORMAL_FONT);
        
        JLabel registerLabel = new JLabel("<html><u>Register Now</u></html>");
        registerLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        registerLabel.setForeground(UIUtils.PRIMARY_COLOR);
        registerLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                dispose();
                new RegisterFrame().setVisible(true);
            }
        });
        
        registerPanel.add(noAccountLabel);
        registerPanel.add(registerLabel);
        
        loginPanel.add(registerPanel);
        
        // Add Enter key listener
        passwordField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin();
                }
            }
        });
        
        mainPanel.add(loginPanel);
        add(mainPanel);
    }
    
    private void handleLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        
        // Validation
        if (!ValidationUtils.isValidEmail(email)) {
            UIUtils.showErrorMessage(this, "Please enter a valid email address!");
            emailField.requestFocus();
            return;
        }
        
        if (!ValidationUtils.isNotEmpty(password)) {
            UIUtils.showErrorMessage(this, "Please enter your password!");
            passwordField.requestFocus();
            return;
        }
        
        // Authenticate
        User user = userController.login(email, password);
        
        if (user != null) {
            UIUtils.showSuccessMessage(this, "Login successful! Welcome " + user.getUsername());
            
            // Navigate to appropriate dashboard based on role
            dispose();
            switch (user.getRole().toUpperCase()) {
                case "ADMIN":
                    new AdminDashboard(user).setVisible(true);
                    break;
                case "FACULTY":
                    new FacultyDashboard(user).setVisible(true);
                    break;
                case "STUDENT":
                    new StudentDashboard(user).setVisible(true);
                    break;
            }
        } else {
            UIUtils.showErrorMessage(this, "Invalid email or password!");
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
    
    private void openForgotPasswordDialog() {
        JDialog dialog = new JDialog(this, "Forgot Password", true);
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        contentPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Reset Password");
        titleLabel.setFont(UIUtils.HEADING_FONT);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JTextField emailInput = UIUtils.createStyledTextField(20);
        JTextField answerInput = UIUtils.createStyledTextField(20);
        JPasswordField newPasswordInput = UIUtils.createStyledPasswordField(20);
        
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        contentPanel.add(new JLabel("Email:"));
        contentPanel.add(emailInput);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        JButton verifyButton = UIUtils.createStyledButton("Verify Email", UIUtils.PRIMARY_COLOR);
        verifyButton.addActionListener(e -> {
            String email = emailInput.getText().trim();
            String question = userController.getSecurityQuestion(email);
            if (question != null) {
                JLabel questionLabel = new JLabel("Security Question: " + question);
                contentPanel.add(questionLabel);
                contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                contentPanel.add(new JLabel("Your Answer:"));
                contentPanel.add(answerInput);
                contentPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                contentPanel.add(new JLabel("New Password:"));
                contentPanel.add(newPasswordInput);
                contentPanel.revalidate();
                contentPanel.repaint();
            } else {
                UIUtils.showErrorMessage(dialog, "Email not found!");
            }
        });
        
        contentPanel.add(verifyButton);
        
        JButton resetButton = UIUtils.createStyledButton("Reset Password", UIUtils.SUCCESS_COLOR);
        resetButton.addActionListener(e -> {
            String email = emailInput.getText().trim();
            String answer = answerInput.getText().trim();
            String newPassword = new String(newPasswordInput.getPassword());
            
            if (userController.verifySecurityAnswer(email, answer)) {
                if (userController.resetPassword(email, newPassword)) {
                    UIUtils.showSuccessMessage(dialog, "Password reset successful!");
                    dialog.dispose();
                }
            } else {
                UIUtils.showErrorMessage(dialog, "Incorrect security answer!");
            }
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(resetButton);
        
        dialog.add(contentPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}
