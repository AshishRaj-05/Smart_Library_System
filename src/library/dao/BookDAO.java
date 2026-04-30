package library.dao;

import java.sql.*;
import java.util.ArrayList;
import library.model.Book;

public class BookDAO {

    // 🔹 Add Book
    public void addBook(Book book) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO books (title, author, category, quantity, status) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());
            ps.setString(5, book.getStatus());

            ps.executeUpdate();
            System.out.println("Book Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Delete Book
    public void deleteBook(int bookId) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM books WHERE book_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);

            ps.executeUpdate();
            System.out.println("Book Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Search Book
    public Book searchBook(int bookId) {
        Book book = null;

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books WHERE book_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return book;
    }

    // 🔹 Show All Books
    public ArrayList<Book> getAllBooks() {

        ArrayList<Book> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM books";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getString("status")
                );

                list.add(b);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    // 🔹 Update Book
    public void updateBook(Book book) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE books SET title=?, author=?, category=?, quantity=?, status=? WHERE book_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());
            ps.setString(5, book.getStatus());
            ps.setInt(6, book.getBookId());

            ps.executeUpdate();
            System.out.println("Book Updated Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}