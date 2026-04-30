package library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDate;

public class IssueDAO {

    public void issueBook(int bookId, int userId) {
        try {
            Connection con = DBConnection.getConnection();

            String checkQuery = "SELECT quantity FROM books WHERE book_id = ?";
            PreparedStatement checkPs = con.prepareStatement(checkQuery);
            checkPs.setInt(1, bookId);
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                int quantity = rs.getInt("quantity");

                if (quantity > 0) {
                    LocalDate issueDate = LocalDate.now();
                    LocalDate returnDate = issueDate.plusDays(14);

                    String issueQuery = "INSERT INTO issued_books "
                            + "(book_id, user_id, issue_date, return_date, fine, status) "
                            + "VALUES (?, ?, ?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(issueQuery);
                    ps.setInt(1, bookId);
                    ps.setInt(2, userId);
                    ps.setDate(3, Date.valueOf(issueDate));
                    ps.setDate(4, Date.valueOf(returnDate));
                    ps.setDouble(5, 0.0);
                    ps.setString(6, "Issued");
                    ps.executeUpdate();

                    String updateQuery = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
                    PreparedStatement updatePs = con.prepareStatement(updateQuery);
                    updatePs.setInt(1, bookId);
                    updatePs.executeUpdate();

                    System.out.println("Book Issued Successfully");
                } else {
                    System.out.println("Book not available");
                }
            } else {
                System.out.println("Book ID not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int issueId) {
        try {
            Connection con = DBConnection.getConnection();

            String getQuery = "SELECT book_id, return_date FROM issued_books WHERE issue_id = ? AND status = 'Issued'";
            PreparedStatement getPs = con.prepareStatement(getQuery);
            getPs.setInt(1, issueId);
            ResultSet rs = getPs.executeQuery();

            if (rs.next()) {
                int bookId = rs.getInt("book_id");
                LocalDate expectedReturnDate = rs.getDate("return_date").toLocalDate();
                LocalDate actualReturnDate = LocalDate.now();

                long lateDays = actualReturnDate.toEpochDay() - expectedReturnDate.toEpochDay();
                double fine = 0;

                if (lateDays > 0) {
                    fine = lateDays * 5;
                }

                String updateIssue = "UPDATE issued_books SET actual_return_date = ?, fine = ?, status = ? WHERE issue_id = ?";
                PreparedStatement ps = con.prepareStatement(updateIssue);
                ps.setDate(1, Date.valueOf(actualReturnDate));
                ps.setDouble(2, fine);
                ps.setString(3, "Returned");
                ps.setInt(4, issueId);
                ps.executeUpdate();

                String updateBook = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
                PreparedStatement updatePs = con.prepareStatement(updateBook);
                updatePs.setInt(1, bookId);
                updatePs.executeUpdate();

                System.out.println("Book Returned Successfully");
                System.out.println("Fine: Rs. " + fine);

            } else {
                System.out.println("Invalid Issue ID or Book already returned");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}