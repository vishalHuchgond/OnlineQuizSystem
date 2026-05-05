package Gui;
import javax.swing.*;
import java.awt.*;

// Dashboard for system administrators
public class AdminDashboardFrame extends JFrame {
    public AdminDashboardFrame() {
        setTitle("Admin Portal - Online Examination System");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize((int)(screenSize.width * 0.6), (int)(screenSize.height * 0.6));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Banner
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setPreferredSize(new Dimension(600, 80));
        JLabel title = new JLabel("Administrator Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Center Panel (Buttons)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton manageQuestionsBtn = createStyledButton("Manage Questions", new Color(52, 152, 219));
        JButton viewResultsBtn = createStyledButton("View Student Results", new Color(46, 204, 113));
        JButton logoutBtn = createStyledButton("Logout", new Color(231, 76, 60));

        gbc.gridy = 0; centerPanel.add(manageQuestionsBtn, gbc);
        gbc.gridy = 1; centerPanel.add(viewResultsBtn, gbc);
        gbc.gridy = 2; centerPanel.add(logoutBtn, gbc);

        add(centerPanel, BorderLayout.CENTER);

        manageQuestionsBtn.addActionListener(e -> new ManageQuestionsFrame());
        viewResultsBtn.addActionListener(e -> new ViewResultsFrame());
        logoutBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(300, 50));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }
}
