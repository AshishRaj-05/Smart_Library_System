package library.ui;

import javax.swing.*;
import java.awt.*;

public class StudentDashboardGUI extends JFrame {

    JButton showBooksBtn, searchBookBtn, requestIssueBtn, requestReturnBtn, logoutBtn;

    public StudentDashboardGUI() {
        setTitle("Student Dashboard - Smart Library System");
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel title = new JLabel("Welcome Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        showBooksBtn = new JButton("Show Books");
        searchBookBtn = new JButton("Search Book");
        requestIssueBtn = new JButton("Request Issue Book");
        requestReturnBtn = new JButton("Request Return Book");
        logoutBtn = new JButton("Logout");

        add(title);
        add(showBooksBtn);
        add(searchBookBtn);
        add(requestIssueBtn);
        add(requestReturnBtn);
        add(logoutBtn);

        showBooksBtn.addActionListener(e -> new ShowBooksGUI());
        searchBookBtn.addActionListener(e -> new SearchBookGUI());
        requestIssueBtn.addActionListener(e -> new BookRequestGUI("Issue"));
        requestReturnBtn.addActionListener(e -> new BookRequestGUI("Return"));

        logoutBtn.addActionListener(e -> {
            new LoginGUI();
            dispose();
        });

        setVisible(true);
    }
}