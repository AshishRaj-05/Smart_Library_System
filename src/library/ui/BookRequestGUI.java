package library.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.LocalDateTime;

import library.dao.DBConnection;
import library.service.Session;

public class BookRequestGUI extends JFrame {

    JTextField bookIdField;
    JButton requestBtn;
    String requestType;

    public BookRequestGUI(String requestType) {
        this.requestType = requestType;

        setTitle(requestType + " Book Request");
        setSize(400, 220);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Book ID:"));
        bookIdField = new JTextField();
        add(bookIdField);

        requestBtn = new JButton("Send " + requestType + " Request");
        add(new JLabel(""));
        add(requestBtn);

        requestBtn.addActionListener(e -> sendRequest());

        setVisible(true);
    }

    private void sendRequest() {
        try {
            int bookId = Integer.parseInt(bookIdField.getText());
            int userId = Session.userId;

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO book_requests "
                    + "(book_id, user_id, request_type, request_date, status) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);
            ps.setInt(2, userId);
            ps.setString(3, requestType);
            ps.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            ps.setString(5, "Pending");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, requestType + " Request Sent Successfully");
            bookIdField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Book ID");
            e.printStackTrace();
        }
    }
}