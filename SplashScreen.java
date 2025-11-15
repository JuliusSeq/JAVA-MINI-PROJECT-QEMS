package main;

import utils.UIUtils;

import javax.swing.*;
import java.awt.*;

/**
 * Splash Screen - Application loading screen with animation
 */
public class SplashScreen extends JFrame {
    
    private JProgressBar progressBar;
    private JLabel statusLabel;
    private JLabel logoLabel;
    
    public SplashScreen() {
        initComponents();
        startLoading();
    }
    
    private void initComponents() {
        setUndecorated(true);
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                int w = getWidth(), h = getHeight();
                Color color1 = UIUtils.PRIMARY_COLOR;
                Color color2 = UIUtils.SECONDARY_COLOR;
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createLineBorder(UIUtils.DARK_COLOR, 2));
        
        // Logo and Title Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        // Logo text
        logoLabel = new JLabel("QEMS");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 72));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Title
        JLabel titleLabel = new JLabel("Quality Education Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Tagline
        JLabel taglineLabel = new JLabel("Empowering Education Through Technology");
        taglineLabel.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        taglineLabel.setForeground(new Color(236, 240, 241));
        taglineLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Version
        JLabel versionLabel = new JLabel("Version 2.0 Professional Edition");
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        versionLabel.setForeground(new Color(236, 240, 241));
        versionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        centerPanel.add(logoLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(titleLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(taglineLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        centerPanel.add(versionLabel);
        
        // Progress Panel
        JPanel progressPanel = new JPanel();
        progressPanel.setOpaque(false);
        progressPanel.setLayout(new BoxLayout(progressPanel, BoxLayout.Y_AXIS));
        progressPanel.setBorder(BorderFactory.createEmptyBorder(20, 80, 40, 80));
        
        // Status Label
        statusLabel = new JLabel("Initializing...");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Progress Bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setPreferredSize(new Dimension(440, 25));
        progressBar.setMaximumSize(new Dimension(440, 25));
        progressBar.setStringPainted(true);
        progressBar.setForeground(UIUtils.SUCCESS_COLOR);
        progressBar.setBackground(new Color(236, 240, 241));
        progressBar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        progressPanel.add(statusLabel);
        progressPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        progressPanel.add(progressBar);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(progressPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    private void startLoading() {
        Timer timer = new Timer(30, null);
        timer.addActionListener(e -> {
            int value = progressBar.getValue();
            
            if (value < 20) {
                statusLabel.setText("Loading system resources...");
            } else if (value < 40) {
                statusLabel.setText("Connecting to database...");
            } else if (value < 60) {
                statusLabel.setText("Initializing modules...");
            } else if (value < 80) {
                statusLabel.setText("Loading user interface...");
            } else if (value < 100) {
                statusLabel.setText("Finalizing setup...");
            }
            
            if (value >= 100) {
                timer.stop();
                dispose();
                // Open Login Frame
                SwingUtilities.invokeLater(() -> {
                    LoginFrame loginFrame = new LoginFrame();
                    loginFrame.setVisible(true);
                });
            } else {
                progressBar.setValue(value + 1);
            }
        });
        timer.start();
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            SplashScreen splash = new SplashScreen();
            splash.setVisible(true);
        });
    }
}
