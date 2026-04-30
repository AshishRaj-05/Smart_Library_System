package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.BookDAO;
import library.model.Book;

public class UpdateBookGUI extends JFrame {

    JTextField idField, titleField, authorField, categoryField, quantityField, statusField;
    JButton updateBtn;

    public UpdateBookGUI() {
        setTitle("Update Book");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 10, 10));

        add(new JLabel("Book ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("New Title:"));
        titleField = new JTextField();
        add(titleField);

        add(new JLabel("New Author:"));
        authorField = new JTextField();
        add(authorField);

        add(new JLabel("New Category:"));
        categoryField = new JTextField();
        add(categoryField);

        add(new JLabel("New Quantity:"));
        quantityField = new JTextField();
        add(quantityField);

        add(new JLabel("Status:"));
        statusField = new JTextField("Available");
        add(statusField);

        updateBtn = new JButton("Update Book");
        add(new JLabel(""));
        add(updateBtn);

        updateBtn.addActionListener(e -> updateBook());

        setVisible(true);
    }

    private void updateBook() {
        try {
            int bookId = Integer.parseInt(idField.getText());
            String title = titleField.getText();
            String author = authorField.getText();
            String category = categoryField.getText();
            int quantity = Integer.parseInt(quantityField.getText());
            String status = statusField.getText();

            Book book = new Book(bookId, title, author, category, quantity, status);

            BookDAO dao = new BookDAO();
            dao.updateBook(book);

            JOptionPane.showMessageDialog(this, "Book Updated Successfully");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter valid data");
        }
    }
}