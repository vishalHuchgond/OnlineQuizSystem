package Gui;
import javax.swing.*;
import java.awt.*;
import Database.ResultDAO;

// Professional Result Display for Students
public class ResultFrame extends JFrame {
    public ResultFrame(String name, String roll, int score) {
        setTitle("Examination Result");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Save result to DB immediately
        ResultDAO.saveResult(roll, score);

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setPreferredSize(new Dimension(500, 70));
        JLabel title = new JLabel("Exam Completion Summary");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Center Content Card
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        JLabel welcome = new JLabel("Congratulations, " + name + "!");
        welcome.setFont(new Font("Arial", Font.BOLD, 18));
        welcome.setForeground(new Color(41, 128, 185));
        gbc.gridy = 0; card.add(welcome, gbc);

        JLabel info = new JLabel("Roll Number: " + roll);
        info.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1; card.add(info, gbc);

        JLabel scoreLabel = new JLabel("Your Total Score: " + score);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(new Color(39, 174, 96));
        gbc.gridy = 2; card.add(scoreLabel, gbc);

        add(card, BorderLayout.CENTER);

        // Footer Actions
        JPanel footer = new JPanel();
        JButton closeBtn = new JButton("Exit Portal");
        closeBtn.setBackground(new Color(231, 76, 60));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFont(new Font("Arial", Font.BOLD, 12));
        closeBtn.setPreferredSize(new Dimension(150, 40));
        closeBtn.addActionListener(e -> System.exit(0));
        footer.add(closeBtn);
        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }
}