package library.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

import library.dao.BookDAO;
import library.model.Book;

public class ShowBooksGUI extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton refreshBtn;

    public ShowBooksGUI() {
        setTitle("Show Books");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Book ID", "Title", "Author", "Category", "Quantity", "Status"
        });

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        refreshBtn = new JButton("Refresh");

        add(scrollPane, BorderLayout.CENTER);
        add(refreshBtn, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> loadBooks());

        loadBooks();

        setVisible(true);
    }

    private void loadBooks() {
        model.setRowCount(0);

        BookDAO dao = new BookDAO();
        ArrayList<Book> books = dao.getAllBooks();

        for (Book b : books) {
            model.addRow(new Object[]{
                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    b.getQuantity(),
                    b.getStatus()
            });
        }
    }
}