package main.java.com.library.storage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import main.java.com.library.model.LibraryItem;
import main.java.com.library.service.ItemFactory;

public class FileStorage {
    private static final String FILE_PATH = "resources/library_data.txt";
    private static final String DELIMITER = ";";

    public List<LibraryItem> loadItems() throws IOException {
        List<LibraryItem> items = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(DELIMITER);
                try {
                    // Dùng Factory để tạo đối tượng
                    items.add(ItemFactory.createItem(data));
                } catch (Exception e) {
                    System.err.println("Lỗi khi đọc dòng dữ liệu: " + line + ". Lỗi: " + e.getMessage());
                }
            }
        }
        return items;
    }

    public void saveItems(List<LibraryItem> items) throws IOException {
        // Dùng PrintWriter để ghi ra file hiệu quả hơn
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (LibraryItem item : items) {
                // Sử dụng StringBuffer đã định nghĩa trong model
                writer.println(item.toFileString()); 
            }
        }
    }
}