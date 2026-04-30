package library.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

import library.dao.DBConnection;
import library.dao.IssueDAO;

public class ViewRequestsGUI extends JFrame {

    JTable table;
    DefaultTableModel model;
    JButton approveBtn, refreshBtn;

    public ViewRequestsGUI() {
        setTitle("View Book Requests");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
                "Request ID", "Book ID", "User ID", "Type", "Date", "Status"
        });

        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        approveBtn = new JButton("Approve Selected");
        refreshBtn = new JButton("Refresh");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(approveBtn);
        bottomPanel.add(refreshBtn);

        add(scroll, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        loadRequests();

        approveBtn.addActionListener(e -> approveRequest());
        refreshBtn.addActionListener(e -> loadRequests());

        setVisible(true);
    }

    private void loadRequests() {
        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM book_requests ORDER BY request_id DESC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("request_id"),
                        rs.getInt("book_id"),
                        rs.getInt("user_id"),
                        rs.getString("request_type"),
                        rs.getTimestamp("request_date"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading requests");
        }
    }

    private void approveRequest() {
        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first");
            return;
        }

        int requestId = (int) model.getValueAt(row, 0);
        int bookId = (int) model.getValueAt(row, 1);
        int userId = (int) model.getValueAt(row, 2);
        String type = (String) model.getValueAt(row, 3);
        String status = (String) model.getValueAt(row, 5);

        if (status.equalsIgnoreCase("Approved")) {
            JOptionPane.showMessageDialog(this, "This request is already approved");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            IssueDAO issueDAO = new IssueDAO();

            if (type.equalsIgnoreCase("Issue")) {
                issueDAO.issueBook(bookId, userId);
            } 
            else if (type.equalsIgnoreCase("Return")) {

                String findQuery = "SELECT issue_id FROM issued_books "
                        + "WHERE book_id = ? AND user_id = ? AND status = 'Issued'";

                PreparedStatement findPs = con.prepareStatement(findQuery);
                findPs.setInt(1, bookId);
                findPs.setInt(2, userId);

                ResultSet rs = findPs.executeQuery();

                if (rs.next()) {
                    int issueId = rs.getInt("issue_id");
                    issueDAO.returnBook(issueId);
                } else {
                    JOptionPane.showMessageDialog(this, "No active issued book found for this student");
                    return;
                }
            }

            String updateQuery = "UPDATE book_requests SET status = 'Approved' WHERE request_id = ?";
            PreparedStatement ps = con.prepareStatement(updateQuery);
            ps.setInt(1, requestId);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Request Approved Successfully");
            loadRequests();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error while approving request");
        }
    }
}