package oop2_project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class StudentDashboard extends JFrame {
    private final JTable courseTable;
    private DefaultTableModel courseModel;
    private int studentId;

    public StudentDashboard(int studentId) {
        this.studentId = studentId;

        setTitle("Student Dashboard");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(248, 249, 250));

        JLabel title = new JLabel("Welcome Student", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(52, 73, 94));
        add(title, BorderLayout.NORTH);

        courseModel = new DefaultTableModel(new String[]{"Course", "Instructor", "Score", "Letter"}, 0);
        courseTable = new JTable(courseModel);
        add(new JScrollPane(courseTable), BorderLayout.CENTER);

        // Buttons
        JButton registerBtn = new JButton("Register in Course");
        JButton viewAssignmentsBtn = new JButton("View Assignments");
        JButton backButton = new JButton("Back");

        registerBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        registerBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openRegisterDialog();
            }
        });

        viewAssignmentsBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        viewAssignmentsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openViewAssignmentsDialog();
            }
        });

        backButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backButton.addActionListener(e -> {
            new WelcomeScreen().setVisible(true);
            dispose();
        });

        JPanel bottom = new JPanel();
        bottom.add(registerBtn);
        bottom.add(viewAssignmentsBtn);
        bottom.add(backButton);
        add(bottom, BorderLayout.SOUTH);

        loadRegisteredCourses();
        setVisible(true);
    }

    private void loadRegisteredCourses() {
        courseModel.setRowCount(0);
        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT c.title, u.name AS instructor, g.score, g.letter " +
                         "FROM registration r " +
                         "JOIN course c ON r.course_id = c.course_id " +
                         "JOIN user u ON c.instructor_id = u.user_id " +
                         "LEFT JOIN grade g ON g.registration_id = r.registration_id " +
                         "WHERE r.student_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                courseModel.addRow(new Object[]{
                        rs.getString("title"),
                        rs.getString("instructor"),
                        rs.getObject("score") == null ? "N/A" : rs.getInt("score"),
                        rs.getString("letter") == null ? "N/A" : rs.getString("letter")
                });
            }
        } catch (SQLException e) {
            showError("Error loading courses: " + e.getMessage());
        }
    }

    private void openRegisterDialog() {
        JComboBox<String> courseBox = new JComboBox<>();

        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT c.course_id, c.title FROM course c " +
                         "WHERE c.course_id NOT IN (SELECT course_id FROM registration WHERE student_id = ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                courseBox.addItem(rs.getInt("course_id") + " - " + rs.getString("title"));
            }
        } catch (SQLException e) {
            showError("Error loading available courses: " + e.getMessage());
            return;
        }

        if (courseBox.getItemCount() == 0) {
            JOptionPane.showMessageDialog(this, "You are already registered in all available courses.");
            return;
        }

        int result = JOptionPane.showConfirmDialog(this, courseBox, "Select a Course to Register", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                int courseId = Integer.parseInt(courseBox.getSelectedItem().toString().split(" - ")[0]);

                try (Connection conn = DBConnection.connect()) {
                    String countSql = "SELECT COUNT(*) AS total FROM registration WHERE course_id = ?";
                    PreparedStatement countStmt = conn.prepareStatement(countSql);
                    countStmt.setInt(1, courseId);
                    ResultSet countRs = countStmt.executeQuery();
                    if (countRs.next() && countRs.getInt("total") >= 30) {
                        JOptionPane.showMessageDialog(this, "This course already has the maximum of 30 students.");
                        return;
                    }

                    String insert = "INSERT INTO registration (student_id, course_id) VALUES (?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(insert);
                    stmt.setInt(1, studentId);
                    stmt.setInt(2, courseId);
                    stmt.executeUpdate();

                    JOptionPane.showMessageDialog(this, "Successfully registered in the course.");
                    loadRegisteredCourses();
                }
            } catch (SQLException e) {
                showError("Error registering course: " + e.getMessage());
            }
        }
    }

    private void openViewAssignmentsDialog() {
        JDialog assignmentDialog = new JDialog(this, "Assignments", true);
        assignmentDialog.setSize(400, 300);
        DefaultTableModel assignmentModel = new DefaultTableModel(new String[]{"Course", "Assignment", "Due Date"}, 0);
        JTable assignmentTable = new JTable(assignmentModel);
        assignmentDialog.add(new JScrollPane(assignmentTable), BorderLayout.CENTER);

        try (Connection conn = DBConnection.connect()) {
            String sql = "SELECT c.title AS course_title, a.title AS assignment_title, a.due_date " +
                         "FROM Assignment a " +
                         "JOIN Course c ON a.course_id = c.course_id " +
                         "JOIN Registration r ON r.course_id = c.course_id " +
                         "WHERE r.student_id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                assignmentModel.addRow(new Object[]{
                        rs.getString("course_title"),
                        rs.getString("assignment_title"),
                        rs.getDate("due_date")
                });
            }
        } catch (SQLException e) {
            showError("Error loading assignments: " + e.getMessage());
        }

        assignmentDialog.setVisible(true);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
