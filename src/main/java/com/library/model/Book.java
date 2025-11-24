package main.java.com.library.model;

import java.time.LocalDate;

public class Book extends LibraryItem {

    public Book(String itemId, String title, String author, String genre, LocalDate publishedDate, int quantity) {
        super(itemId, title, author, genre, publishedDate, quantity);
    }

    @Override
    public String getItemType() {
        return "BOOK";
    }

    // Dùng StringBuffer cho mục đích giả lập đa luồng (ví dụ: khi ghi file)
    @Override
    public String toFileString() {
        StringBuffer sb = new StringBuffer();
        sb.append(getItemType()).append(";");
        sb.append(getItemId()).append(";");
        sb.append(getTitle()).append(";");
        sb.append(getAuthor()).append(";");
        sb.append(getGenre()).append(";");
        sb.append(getPublishedDate().toString()).append(";");
        sb.append(getQuantity());
        return sb.toString();
    }

    @Override
    public String getISBN() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getISBN'");
    }

    @Override
    public String getCategory() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCategory'");
    }
}
// Tương tự, tạo file Magazine.java nếu cần.