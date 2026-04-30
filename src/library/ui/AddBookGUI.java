package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.BookDAO;
import library.model.Book;

public class AddBookGUI extends JFrame {

    JTextField titleField, authorField, categoryField, quantityField;
    JButton addBtn;

    public AddBookGUI() {
        setTitle("Add Book");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Book Title:"));
        titleField = new JTextField();
        add(titleField);

        add(new JLabel("Author:"));
        authorField = new JTextField();
        add(authorField);

        add(new JLabel("Category:"));
        categoryField = new JTextField();
        add(categoryField);

        add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        add(quantityField);

        addBtn = new JButton("Add Book");
        add(new JLabel(""));
        add(addBtn);

        addBtn.addActionListener(e -> addBook());

        setVisible(true);
    }

    private void addBook() {
        try {
            String title = titleField.getText();
            String author = authorField.getText();
            String category = categoryField.getText();
            int quantity = Integer.parseInt(quantityField.getText());

            Book book = new Book(0, title, author, category, quantity, "Available");

            BookDAO dao = new BookDAO();
            dao.addBook(book);

            JOptionPane.showMessageDialog(this, "Book Added Successfully");

            titleField.setText("");
            authorField.setText("");
            categoryField.setText("");
            quantityField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid data");
        }
    }
}