package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.IssueDAO;

public class IssueBookGUI extends JFrame {

    JTextField bookIdField, userIdField;
    JButton issueBtn;

    public IssueBookGUI() {
        setTitle("Issue Book");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Book ID:"));
        bookIdField = new JTextField();
        add(bookIdField);

        add(new JLabel("User ID:"));
        userIdField = new JTextField();
        add(userIdField);

        issueBtn = new JButton("Issue Book");
        add(new JLabel(""));
        add(issueBtn);

        issueBtn.addActionListener(e -> issueBook());

        setVisible(true);
    }

    private void issueBook() {
        try {
            int bookId = Integer.parseInt(bookIdField.getText());
            int userId = Integer.parseInt(userIdField.getText());

            IssueDAO dao = new IssueDAO();
            dao.issueBook(bookId, userId);

            JOptionPane.showMessageDialog(this, "Book Issued Successfully");

            bookIdField.setText("");
            userIdField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid Book ID and User ID");
        }
    }
}