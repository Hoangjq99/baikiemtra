package main.java.com.library.model;

import java.time.LocalDate;
import java.util.Objects;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    private String itemId;
    private String title;
    private String author;
    private String genre;
    private LocalDate publishedDate;
    private int quantity;

    // Constructor, Getters, Setters...
    public LibraryItem(String itemId, String title, String author, String genre, LocalDate publishedDate, int quantity) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishedDate = publishedDate;
        this.quantity = quantity;
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public LocalDate getPublishedDate() { return publishedDate; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setTitle(String title) { this.title = title; }
    // ... các setters khác ...

    // Phương thức trừu tượng để lấy loại Item (cho Factory)
    public abstract String getItemType();

    @Override
    public int hashCode() {
        return Objects.hash(itemId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LibraryItem other = (LibraryItem) obj;
        return Objects.equals(itemId, other.itemId);
    }
    
    // Sử dụng Comparable để so sánh mặc định theo itemId
    @Override
    public int compareTo(LibraryItem other) {
        return this.itemId.compareTo(other.itemId);
    }
    
    // Phương thức cho định dạng lưu file
    public abstract String toFileString();

    @Override
    public String toString() {
        // Dùng StringBuilder cho việc xây dựng chuỗi hiệu quả
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("ID: %s | Tiêu đề: %s | Tác giả: %s | Thể loại: %s",
                itemId, title, author, genre));
        sb.append(String.format(" | Ngày XB: %s | Số lượng: %d", 
                publishedDate.toString(), quantity));
        return sb.toString();
    }

    public abstract String getISBN();

    public abstract String getCategory();
}