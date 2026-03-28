
package oop2_project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WelcomeScreen extends JFrame {
    public WelcomeScreen() {
        setTitle("Welcome");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        
        // Set the layout
        setLayout(new BorderLayout());

        // Create an image label
        JLabel imageLabel = new JLabel(new ImageIcon("C:\\Users\\elaf\\Documents\\NetBeansProjects\\OOP2_project\\src\\oop2_project\\images\\logo.png")); // Update with your image path
        imageLabel.setLayout(new BorderLayout());
        
        // Create a panel for the welcome message
        JPanel messagePanel = new JPanel();
        messagePanel.setBackground(new Color(245, 245, 245));
        JLabel welcomeLabel = new JLabel("Welcome to our Application!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        messagePanel.add(welcomeLabel);
        
        // Create a panel for buttons
        JPanel buttonPanel = new JPanel();
        JButton loginButton = new JButton("Login");
        JButton signupButton = new JButton("Sign Up");
        
        // Action listeners for buttons
        loginButton.addActionListener(new ActionListener() {
    @Override
         public void actionPerformed(ActionEvent e) {
        new LoginScreen(); // Open the login screen
        dispose(); // Close the current welcome screen
    }
});

        signupButton.addActionListener(new ActionListener() {
          @Override
           public void actionPerformed(ActionEvent e) {
        new SignupScreen(); // Open the signup screen
        dispose(); // Close the current welcome screen
    }
});
        buttonPanel.add(loginButton);
        buttonPanel.add(signupButton);

        // Add components to the image label
        imageLabel.add(messagePanel, BorderLayout.NORTH); // Place message at the top
        imageLabel.add(buttonPanel, BorderLayout.SOUTH); // Place buttons at the bottom

        // Add the image label to the frame
        add(imageLabel, BorderLayout.CENTER);
        
        setVisible(true);
    }


}