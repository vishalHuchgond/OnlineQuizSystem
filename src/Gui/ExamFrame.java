package Gui;
import javax.swing.*;
import java.awt.*;
import Model.Question;
import Database.QuestionDAO;
import Timer.ExamTimer;
import java.util.ArrayList;

// Main Exam Interface for Students
public class ExamFrame extends JFrame {
    private ArrayList<Question> questions;
    private String[] studentAnswers;
    private int index = 0;
    private int totalQuestions = 0;
    
    private JLabel questionLabel, timerLabel, attemptedLabel;
    private JRadioButton optA, optB, optC, optD;
    private ButtonGroup group;
    private String studentName, rollNo;

    public ExamFrame(String name, String roll) {
        this.studentName = name;
        this.rollNo = roll;
        
        // Window Setup
        setTitle("Online Examination - Portal");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize((int)(screenSize.width * 0.6), (int)(screenSize.height * 0.6));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Load Data
        questions = QuestionDAO.getAllQuestions();
        totalQuestions = questions.size();
        studentAnswers = new String[totalQuestions];

        // Top Header: Stats & Timer
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(41, 128, 185));
        header.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        attemptedLabel = new JLabel("Attempted: 0/" + totalQuestions);
        attemptedLabel.setForeground(Color.WHITE);
        attemptedLabel.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(attemptedLabel, BorderLayout.WEST);

        timerLabel = new JLabel("Time: 00:00");
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 14));
        header.add(timerLabel, BorderLayout.EAST);
        
        new ExamTimer(timerLabel, this).start();
        add(header, BorderLayout.NORTH);

        // Center Content: Question & Options
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(50, 50, 30, 50));

        questionLabel = new JLabel("Question Text");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        content.add(questionLabel);
        content.add(Box.createRigidArea(new Dimension(0, 20)));

        optA = new JRadioButton(); optA.setFont(new Font("Arial", Font.PLAIN, 14));
        optB = new JRadioButton(); optB.setFont(new Font("Arial", Font.PLAIN, 14));
        optC = new JRadioButton(); optC.setFont(new Font("Arial", Font.PLAIN, 14));
        optD = new JRadioButton(); optD.setFont(new Font("Arial", Font.PLAIN, 14));

        group = new ButtonGroup();
        group.add(optA); group.add(optB); group.add(optC); group.add(optD);

        content.add(optA); content.add(Box.createRigidArea(new Dimension(0, 10)));
        content.add(optB); content.add(Box.createRigidArea(new Dimension(0, 10)));
        content.add(optC); content.add(Box.createRigidArea(new Dimension(0, 10)));
        content.add(optD);

        add(content, BorderLayout.CENTER);

        // Bottom Footer: Navigation Buttons
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        JButton prevBtn = new JButton("Previous");
        JButton nextBtn = new JButton("Next");
        JButton submitBtn = new JButton("Submit Exam");

        styleButton(prevBtn, Color.GRAY);
        styleButton(nextBtn, new Color(41, 128, 185));
        styleButton(submitBtn, new Color(39, 174, 96));

        footer.add(prevBtn);
        footer.add(nextBtn);
        footer.add(submitBtn);
        add(footer, BorderLayout.SOUTH);

        // Navigation Actions
        prevBtn.addActionListener(e -> navigate(-1));
        nextBtn.addActionListener(e -> navigate(1));
        submitBtn.addActionListener(e -> submitExam());

        loadQuestion();
        setVisible(true);
    }

    // Apply professional styling to buttons
    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(120, 35));
    }

    // Refresh UI with current question data
    private void loadQuestion() {
        Question q = questions.get(index);
        questionLabel.setText("<html>" + q.getQuestion() + "</html>");
        optA.setText(q.getOptionA());
        optB.setText(q.getOptionB());
        optC.setText(q.getOptionC());
        optD.setText(q.getOptionD());
        
        group.clearSelection();
        String saved = studentAnswers[index];
        if (saved != null) {
            if (saved.equals(q.getOptionA())) optA.setSelected(true);
            else if (saved.equals(q.getOptionB())) optB.setSelected(true);
            else if (saved.equals(q.getOptionC())) optC.setSelected(true);
            else if (saved.equals(q.getOptionD())) optD.setSelected(true);
        }
    }

    // Move between questions
    private void navigate(int delta) {
        saveAnswer();
        index += delta;
        if (index < 0) index = 0;
        if (index >= totalQuestions) index = totalQuestions - 1;
        loadQuestion();
    }

    // Store student's choice in memory
    private void saveAnswer() {
        if (optA.isSelected()) studentAnswers[index] = questions.get(index).getOptionA();
        else if (optB.isSelected()) studentAnswers[index] = questions.get(index).getOptionB();
        else if (optC.isSelected()) studentAnswers[index] = questions.get(index).getOptionC();
        else if (optD.isSelected()) studentAnswers[index] = questions.get(index).getOptionD();
        updateAttemptedCount();
    }

    // Update the 'Attempted' label in the header
    private void updateAttemptedCount() {
        int count = 0;
        for (String ans : studentAnswers) {
            if (ans != null) count++;
        }
        attemptedLabel.setText("Attempted: " + count + "/" + totalQuestions);
    }

    // Calculate final score and finish exam
    public void submitExam() {
        saveAnswer();
        int score = 0;
        for (int i = 0; i < totalQuestions; i++) {
            if (studentAnswers[i] != null && studentAnswers[i].equals(questions.get(i).getCorrectAnswer())) {
                score += questions.get(i).getMarks();
            }
        }
        new ResultFrame(studentName, rollNo, score);
        dispose();
    }
}