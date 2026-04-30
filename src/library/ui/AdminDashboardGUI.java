package library.ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardGUI extends JFrame {

    JButton addBookBtn, showBooksBtn, searchBookBtn, deleteBookBtn, updateBookBtn,
            issueBookBtn, returnBookBtn, viewRequestsBtn, logoutBtn;

    public AdminDashboardGUI() {
        setTitle("Admin Dashboard - Smart Library System");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(10, 1, 10, 10));

        JLabel title = new JLabel("Welcome Admin", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        addBookBtn = new JButton("Add Book");
        showBooksBtn = new JButton("Show Books");
        searchBookBtn = new JButton("Search Book");
        deleteBookBtn = new JButton("Delete Book");
        updateBookBtn = new JButton("Update Book");
        issueBookBtn = new JButton("Issue Book");
        returnBookBtn = new JButton("Return Book");
        viewRequestsBtn = new JButton("View Requests");
        logoutBtn = new JButton("Logout");

        add(title);
        add(addBookBtn);
        add(showBooksBtn);
        add(searchBookBtn);
        add(deleteBookBtn);
        add(updateBookBtn);
        add(issueBookBtn);
        add(returnBookBtn);
        add(viewRequestsBtn);
        add(logoutBtn);

        addBookBtn.addActionListener(e -> new AddBookGUI());
        showBooksBtn.addActionListener(e -> new ShowBooksGUI());
        searchBookBtn.addActionListener(e -> new SearchBookGUI());
        deleteBookBtn.addActionListener(e -> new DeleteBookGUI());
        updateBookBtn.addActionListener(e -> new UpdateBookGUI());
        issueBookBtn.addActionListener(e -> new IssueBookGUI());
        returnBookBtn.addActionListener(e -> new ReturnBookGUI());
        viewRequestsBtn.addActionListener(e -> new ViewRequestsGUI());

        logoutBtn.addActionListener(e -> {
            new LoginGUI();
            dispose();
        });

        setVisible(true);
    }
}