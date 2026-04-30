package library.ui;

import javax.swing.*;
import java.awt.*;

import library.dao.BookDAO;
import library.model.Book;

public class SearchBookGUI extends JFrame {

    JTextField bookIdField;
    JTextArea resultArea;
    JButton searchBtn;

    public SearchBookGUI() {
        setTitle("Search Book");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        topPanel.add(new JLabel("Book ID:"));
        bookIdField = new JTextField();
        topPanel.add(bookIdField);

        searchBtn = new JButton("Search");
        topPanel.add(searchBtn);

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchBtn.addActionListener(e -> searchBook());

        setVisible(true);
    }

    private void searchBook() {
        try {
            int bookId = Integer.parseInt(bookIdField.getText());

            BookDAO dao = new BookDAO();
            Book book = dao.searchBook(bookId);

            if (book != null) {
                resultArea.setText(
                        "Book ID: " + book.getBookId() +
                        "\nTitle: " + book.getTitle() +
                        "\nAuthor: " + book.getAuthor() +
                        "\nCategory: " + book.getCategory() +
                        "\nQuantity: " + book.getQuantity() +
                        "\nStatus: " + book.getStatus()
                );
            } else {
                resultArea.setText("Book not found");
            }

        } catch (Exception e) {
            resultArea.setText("Please enter valid Book ID");
        }
    }
}