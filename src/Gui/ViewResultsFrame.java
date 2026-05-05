package Gui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import Database.ResultDAO;

// Frame to view all student exam results
public class ViewResultsFrame extends JFrame {
    public ViewResultsFrame() {
        setTitle("Examination Results - Analytics");
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize((int)(screenSize.width * 0.6), (int)(screenSize.height * 0.6));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Banner
        JPanel header = new JPanel();
        header.setBackground(new Color(46, 204, 113));
        JLabel title = new JLabel("Student Information");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title);
        add(header, BorderLayout.NORTH);

        String[] columns = {"Roll No", "Student Name", "Total Score"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        List<String[]> results = ResultDAO.getAllResultsDetailed();
        for (String[] row : results) {
            model.addRow(row);
        }

        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
