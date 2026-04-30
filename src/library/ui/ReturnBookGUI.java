package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.IssueDAO;

public class ReturnBookGUI extends JFrame {

    JTextField issueIdField;
    JButton returnBtn;

    public ReturnBookGUI() {
        setTitle("Return Book");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Issue ID:"));
        issueIdField = new JTextField();
        add(issueIdField);

        returnBtn = new JButton("Return Book");
        add(new JLabel(""));
        add(returnBtn);

        returnBtn.addActionListener(e -> returnBook());

        setVisible(true);
    }

    private void returnBook() {
        try {
            int issueId = Integer.parseInt(issueIdField.getText());

            IssueDAO dao = new IssueDAO();
            dao.returnBook(issueId);

            JOptionPane.showMessageDialog(this, "Book Returned Successfully");

            issueIdField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid Issue ID");
        }
    }
}