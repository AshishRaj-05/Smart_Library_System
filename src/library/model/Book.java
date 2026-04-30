package library.model;

public class Book {

    private int bookId;
    private String title;
    private String author;
    private String category;
    private int quantity;
    private String status;

    // Constructor
    public Book(int bookId, String title, String author, String category, int quantity, String status) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.category = category;
        this.quantity = quantity;
        this.status = status;
    }

    // Getters
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }

    // Setters
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setStatus(String status) { this.status = status; }
}