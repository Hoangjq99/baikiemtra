package main.java.com.library.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import main.java.com.library.model.Book;
import main.java.com.library.model.LibraryItem;

public class ItemFactory {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public static LibraryItem createItem(String[] data) {
        String itemType = data[0];
        String itemId = data[1];
        String title = data[2];
        String author = data[3];
        String genre = data[4];
        LocalDate publishedDate = LocalDate.parse(data[5], DATE_FORMATTER);
        int quantity = Integer.parseInt(data[6]);

        // Logic tạo đối tượng dựa trên loại item
        switch (itemType) {
            case "BOOK":
                return new Book(itemId, title, author, genre, publishedDate, quantity);
            case "MAGAZINE":
                // return new Magazine(...); // Tùy chọn, thêm lớp Magazine
                return new Book(itemId, title, author, genre, publishedDate, quantity); // Giả định là Book nếu chưa có Magazine
            default:
                throw new IllegalArgumentException("Unsupported item type: " + itemType);
        }
    }
}