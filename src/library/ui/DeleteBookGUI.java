package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.BookDAO;

public class DeleteBookGUI extends JFrame {

    JTextField bookIdField;
    JButton deleteBtn;

    public DeleteBookGUI() {
        setTitle("Delete Book");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Book ID:"));
        bookIdField = new JTextField();
        add(bookIdField);

        deleteBtn = new JButton("Delete Book");
        add(new JLabel(""));
        add(deleteBtn);

        deleteBtn.addActionListener(e -> deleteBook());

        setVisible(true);
    }

    private void deleteBook() {
        try {
            int bookId = Integer.parseInt(bookIdField.getText());

            BookDAO dao = new BookDAO();
            dao.deleteBook(bookId);

            JOptionPane.showMessageDialog(this, "Book Deleted Successfully");
            bookIdField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter valid Book ID");
        }
    }
}