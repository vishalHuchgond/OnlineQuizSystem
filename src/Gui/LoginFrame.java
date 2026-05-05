package Gui;
import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;
import Database.AdminDAO;

// Main Login window with direct Admin and Student menu triggers
public class LoginFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JLabel headerLabel;
    private JTextField studentNameField, studentRollField;
    private JTextField adminNameField, adminEmpField;

    public LoginFrame() {
        setTitle("Online Examination System");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        // Header
        headerLabel = new JLabel("Welcome to Online Exam", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 22));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        headerLabel.setOpaque(true);
        headerLabel.setBackground(new Color(240, 240, 240));
        add(headerLabel, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        
        JMenu studentMenu = new JMenu("Student");
        studentMenu.addMenuListener(new SimpleMenuListener(() -> {
            cardLayout.show(mainPanel, "Student");
            headerLabel.setText("Student Portal");
            headerLabel.setForeground(new Color(0, 102, 204));
        }));
        
        JMenu adminMenu = new JMenu("Admin");
        adminMenu.addMenuListener(new SimpleMenuListener(() -> {
            cardLayout.show(mainPanel, "Admin");
            headerLabel.setText("Admin Portal");
            headerLabel.setForeground(new Color(204, 0, 0));
        }));

        menuBar.add(studentMenu);
        menuBar.add(adminMenu);
        setJMenuBar(menuBar);

        // Panels
        mainPanel.add(createStudentPanel(), "Student");
        mainPanel.add(createAdminPanel(), "Admin");

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private class SimpleMenuListener implements MenuListener {
        private Runnable action;
        public SimpleMenuListener(Runnable action) { this.action = action; }
        @Override public void menuSelected(MenuEvent e) { action.run(); }
        @Override public void menuDeselected(MenuEvent e) {}
        @Override public void menuCanceled(MenuEvent e) {}
    }

    private JPanel createStudentPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Student Name:"), gbc);
        studentNameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(studentNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Roll Number:"), gbc);
        studentRollField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(studentRollField, gbc);

        JButton startButton = new JButton("Proceed to Exam");
        styleButton(startButton, new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(startButton, gbc);

        startButton.addActionListener(e -> {
            String name = studentNameField.getText();
            String roll = studentRollField.getText();
            if (name.isEmpty() || roll.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all student details.");
                return;
            }
            Database.StudentDAO.saveStudent(name, roll);
            new ExamFrame(name, roll);
            dispose();
        });

        return panel;
    }

    private JPanel createAdminPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Admin Name:"), gbc);
        adminNameField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(adminNameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Employee ID:"), gbc);
        adminEmpField = new JTextField(15);
        gbc.gridx = 1;
        panel.add(adminEmpField, gbc);

        JButton loginButton = new JButton("Admin Sign In");
        styleButton(loginButton, new Color(204, 0, 0));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String name = adminNameField.getText();
            String empId = adminEmpField.getText();
            
            if (name.isEmpty() || empId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all admin details.");
                return;
            }

            // Database Login Logic
            if (!AdminDAO.adminExists(empId)) {
                AdminDAO.registerAdmin(empId, name);
                JOptionPane.showMessageDialog(this, "New Admin Registered & Logged In!");
            }
            
            new AdminDashboardFrame();
            dispose();
        });

        return panel;
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
    }
}
