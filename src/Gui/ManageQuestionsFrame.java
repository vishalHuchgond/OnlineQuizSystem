package Gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import Model.Question;
import Database.QuestionDAO;

// Interface to add and delete questions
public class ManageQuestionsFrame extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;

    public ManageQuestionsFrame() {
        setTitle("Manage Questions");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize((int)(screenSize.width * 0.6), (int)(screenSize.height * 0.6));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // Top Banner
        JPanel header = new JPanel();
        header.setBackground(new Color(52, 152, 219));
        JLabel title = new JLabel("Question Management Bank");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // Table
        String[] columns = {"S.No", "Question", "Option A", "Option B", "Option C", "Option D", "Answer", "Marks"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        loadQuestions();

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(Color.WHITE);
        JButton addBtn = createActionBtn("Add New Question", new Color(46, 204, 113));
        JButton editBtn = createActionBtn("Edit Selected", new Color(241, 196, 15));
        JButton deleteBtn = createActionBtn("Delete Selected", new Color(231, 76, 60));
        JButton refreshBtn = createActionBtn("Refresh Data", Color.LIGHT_GRAY);

        btnPanel.add(addBtn);
        btnPanel.add(editBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(refreshBtn);
        add(btnPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> showAddDialog());
        editBtn.addActionListener(e -> showEditDialog());
        deleteBtn.addActionListener(e -> deleteSelected());
        refreshBtn.addActionListener(e -> loadQuestions());

        setVisible(true);
    }

    private void showEditDialog() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a question to edit");
            return;
        }

        ArrayList<Question> questions = QuestionDAO.getAllQuestions();
        Question qToEdit = questions.get(row);

        JTextField qField = new JTextField(qToEdit.getQuestion());
        JTextField aField = new JTextField(qToEdit.getOptionA());
        JTextField bField = new JTextField(qToEdit.getOptionB());
        JTextField cField = new JTextField(qToEdit.getOptionC());
        JTextField dField = new JTextField(qToEdit.getOptionD());
        JTextField ansField = new JTextField(qToEdit.getCorrectAnswer());
        JTextField marksField = new JTextField(String.valueOf(qToEdit.getMarks()));

        Object[] message = {
            "Question:", qField,
            "Option A:", aField,
            "Option B:", bField,
            "Option C:", cField,
            "Option D:", dField,
            "Correct Answer (A/B/C/D or Text):", ansField,
            "Marks:", marksField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Edit Question", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Question updatedQ = new Question(
                    qToEdit.getId(), qField.getText(), aField.getText(), bField.getText(),
                    cField.getText(), dField.getText(), ansField.getText(),
                    Integer.parseInt(marksField.getText())
                );
                if (QuestionDAO.updateQuestion(updatedQ)) {
                    JOptionPane.showMessageDialog(this, "Question Updated Successfully");
                    loadQuestions();
                } else {
                    JOptionPane.showMessageDialog(this, "Error updating question");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        }
    }

    private JButton createActionBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        if(bg != Color.LIGHT_GRAY) btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        return btn;
    }

    private void loadQuestions() {
        tableModel.setRowCount(0);
        ArrayList<Question> questions = QuestionDAO.getAllQuestions();
        int serialNo = 1;
        for (Question q : questions) {
            tableModel.addRow(new Object[]{
                serialNo++, q.getQuestion(), q.getOptionA(), q.getOptionB(), 
                q.getOptionC(), q.getOptionD(), q.getCorrectAnswer(), q.getMarks()
            });
        }
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a question to delete");
            return;
        }
        // Get the actual Question ID from the DAO's list (since table shows S.No)
        ArrayList<Question> questions = QuestionDAO.getAllQuestions();
        int id = questions.get(row).getId();
        
        if (QuestionDAO.deleteQuestion(id)) {
            JOptionPane.showMessageDialog(this, "Question Deleted");
            loadQuestions();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete question");
        }
    }

    private void showAddDialog() {
        JTextField qField = new JTextField();
        JTextField aField = new JTextField();
        JTextField bField = new JTextField();
        JTextField cField = new JTextField();
        JTextField dField = new JTextField();
        JTextField ansField = new JTextField();
        JTextField marksField = new JTextField("1");

        Object[] message = {
            "Question:", qField,
            "Option A:", aField,
            "Option B:", bField,
            "Option C:", cField,
            "Option D:", dField,
            "Correct Answer (A/B/C/D):", ansField,
            "Marks:", marksField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add New Question", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                int nextId = QuestionDAO.getNextQuestionId();
                Question q = new Question(
                    nextId, qField.getText(), aField.getText(), bField.getText(),
                    cField.getText(), dField.getText(), ansField.getText().toUpperCase(),
                    Integer.parseInt(marksField.getText())
                );
                if (QuestionDAO.addQuestion(q)) {
                    JOptionPane.showMessageDialog(this, "Question Added");
                    loadQuestions();
                } else {
                    JOptionPane.showMessageDialog(this, "Error adding question");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input: " + ex.getMessage());
            }
        }
    }
}
