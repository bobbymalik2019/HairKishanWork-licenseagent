package com.pancait.licenseagent;
import org.springframework.stereotype.Component;
//import javax.annotation.PostConstruct;
import jakarta.annotation.PostConstruct;
import java.awt.*;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

@Component
public class TrayManager {

    private TrayIcon trayIcon;    
    private SystemTray tray; 
    private JFrame dashboardFrame;

    @PostConstruct
    public void init() {
        EventQueue.invokeLater(this::initTray);
    }

private void initTray() {
        if (!SystemTray.isSupported()) {
            System.err.println("System tray not supported on this platform.");
            return;
        }

        try {
            tray = SystemTray.getSystemTray();

            URL imageURL = getClass().getResource("/images/Agent_fixed_16.png");
            if (imageURL == null) {
                System.err.println("Icon not found: /images/Agent_fixed_16.png");
                return;
            }

            Image image = Toolkit.getDefaultToolkit().getImage(imageURL);

            PopupMenu menu = new PopupMenu();

            // 1. Open Dashboard Menu Item
            MenuItem openItem = new MenuItem("Open PanCAIT Smart Agent");
            openItem.addActionListener(e -> {
                System.out.println("OPEN CLICKED");
                openDashboard();
                 });

            menu.add(openItem);
            menu.addSeparator();

            MenuItem exitItem = new MenuItem("Exit");
            exitItem.addActionListener(e -> System.exit(0));
            menu.add(exitItem);

            //trayIcon = new TrayIcon(image, "PanCAIT Smart Agent", menu);
            trayIcon = new TrayIcon(image, "PanCAIT Smart Agent");
            trayIcon.setImageAutoSize(true);
            trayIcon.setPopupMenu(menu);

            tray.add(trayIcon);

            trayIcon.displayMessage(
                "Agent Active",
                "Collecting metrics silently...",
                TrayIcon.MessageType.INFO
            );

        } catch (AWTException e) {
            e.printStackTrace();
        }
    }    

    private void openDashboard() {
        EventQueue.invokeLater(() -> {

            if (dashboardFrame != null) {
                dashboardFrame.setVisible(true);
                dashboardFrame.toFront();
                return;
            }

            dashboardFrame = new JFrame("PanCAIT Smart Agent");
            //Color pancaitBlue = new Color(11, 44, 95); do this if you like to match the color witht the site color
            //dashboardFrame.getContentPane().setBackground(pancaitBlue);

            Image icon = new ImageIcon(
            getClass().getResource("/images/Agent_fixed_16.png")
            ).getImage();   
            dashboardFrame.setIconImage(icon);

            dashboardFrame.setSize(500, 400);
            dashboardFrame.setLocationRelativeTo(null);
            dashboardFrame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

            JTabbedPane tabbedPane = new JTabbedPane();

            tabbedPane.addTab("Login", createLoginPanel());

            JPanel statusPanel = new JPanel();
            statusPanel.add(new JLabel("Agent Status: ACTIVE"));
            tabbedPane.addTab("Status", statusPanel);

            JPanel logsPanel = new JPanel();
            logsPanel.add(new JLabel("Logs will appear here"));
            tabbedPane.addTab("Logs", logsPanel);

            JPanel settingsPanel = new JPanel();
            settingsPanel.add(new JLabel("Settings"));
            tabbedPane.addTab("Settings", settingsPanel);

            dashboardFrame.add(tabbedPane);
            dashboardFrame.setVisible(true);
            });
        }
        
        /// This is a simple login panel for demonstration. 
        // You can expand it with actual authentication logic.
        /// 
        private JPanel createLoginPanel() {

            JPanel panel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();

            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.anchor = GridBagConstraints.WEST;

            // Row 1 - User ID
            gbc.gridx = 0;
            gbc.gridy = 0;
            panel.add(new JLabel("User ID:"), gbc);

            gbc.gridx = 1;
            JTextField userIdField = new JTextField(20);
            panel.add(userIdField, gbc);

            // Row 2 - Password
            gbc.gridx = 0;
            gbc.gridy = 1;
            panel.add(new JLabel("Password:"), gbc);

            gbc.gridx = 1;
            JPasswordField passwordField = new JPasswordField(20);
            panel.add(passwordField, gbc);

            // Row 3 - License Key
            gbc.gridx = 0;
            gbc.gridy = 2;
            panel.add(new JLabel("License Key:"), gbc);

            gbc.gridx = 1;
            JTextField keyField = new JTextField(20);
            panel.add(keyField, gbc);

            // Row 4 - Button
            gbc.gridx = 1;
            gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.CENTER;

            JButton submitButton = new JButton("Submit");
            panel.add(submitButton, gbc);

            // Action (for now just print)
            submitButton.addActionListener(e -> {
                String userId = userIdField.getText();
                String password = new String(passwordField.getPassword());
                String key = keyField.getText();

                System.out.println("UserID: " + userId);
                System.out.println("Password: " + password);
                System.out.println("Key: " + key);
            });

            return panel;
        }
}