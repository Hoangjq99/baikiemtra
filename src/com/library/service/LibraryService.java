package com.library.service;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import main.java.com.library.model.LibraryItem;
import main.java.com.library.storage.FileStorage;

public class LibraryService {
    // Dependency Injection: Sử dụng tầng Storage
    private final FileStorage storage = new FileStorage(); 
    // Danh sách sách trong bộ nhớ (cache)
    private List<LibraryItem> items;

    // Khởi tạo: Load dữ liệu từ file vào bộ nhớ
    public LibraryService() throws IOException {
        this.items = storage.loadItems();
    }
    
    // 1. CREATE: Thêm sách mới
    public void addItem(LibraryItem item) throws IOException {
        // Kiểm tra tính toàn vẹn (ISBN duy nhất)
        boolean isDuplicate = items.stream().anyMatch(i -> i.getISBN().equalsIgnoreCase(item.getISBN()));
        
        if (isDuplicate) {
            // Ném lỗi đầu vào không hợp lệ
            throw new IllegalArgumentException("Lỗi: ISBN đã tồn tại trong thư viện.");
        }
        
        items.add(item);
        storage.saveItems(items); // Ghi lại vào file
    }

    // 2. READ: Tra cứu chính xác bằng ISBN
    public LibraryItem lookupItemByISBN(String isbn) {
        return items.stream()
                .filter(i -> i.getISBN().equalsIgnoreCase(isbn))
                .findFirst()
                // Ném ngoại lệ nếu không tìm thấy
                .orElseThrow();
    }
    
    // 3. UPDATE: Cập nhật sách
    public void updateItem(LibraryItem updatedItem) throws IOException {
        // Xác nhận sự tồn tại của sách cũ (sẽ ném exception nếu không tìm thấy)
        LibraryItem existingItem = lookupItemByISBN(updatedItem.getISBN()); 
        
        // Tìm vị trí của sách cũ và thay thế bằng sách mới
        int index = items.indexOf(existingItem);
        if (index >= 0) {
            items.set(index, updatedItem); 
            storage.saveItems(items); // Ghi lại vào file
        }
    }
    
    // 4. DELETE: Xóa sách
    public void deleteItem(String isbn) throws IOException {
        // Xóa sách dựa trên điều kiện và kiểm tra có phần tử nào bị xóa không
        boolean removed = items.removeIf(i -> i.getISBN().equalsIgnoreCase(isbn)); 
        
        if (!removed) {
            // Ném lỗi nếu không tìm thấy sách để xóa
            throw new ItemNotFoundException();
        }
        storage.saveItems(items); // Ghi lại vào file
    }
    
    // 5. READ: Tìm kiếm linh hoạt
    public List<LibraryItem> searchItems(String keyword) {
        final String searchKeyword = keyword.toLowerCase();
        
        return items.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(searchKeyword) ||
                             i.getAuthor().toLowerCase().contains(searchKeyword) ||
                             i.getCategory().toLowerCase().contains(searchKeyword))
                .collect(Collectors.toList());
    }
    
    // 6. READ: Lọc và Phân trang
    public List<LibraryItem> filterAndPaginateItems(String category, int page, int itemsPerPage) {
        List<LibraryItem> filteredList = items.stream()
                .filter(i -> i.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());

        // Tính toán startIndex và endIndex
        int startIndex = (page - 1) * itemsPerPage;
        int endIndex = Math.min(startIndex + itemsPerPage, filteredList.size());
        if (startIndex >= filteredList.size() || page < 1) {
            return List.of(); // Trả về danh sách rỗng nếu trang không hợp lệ
        }

        return filteredList.subList(startIndex, endIndex);
    }

	public static LibraryService getInstance() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getInstance'");
	}

	public LibraryItem getItemById(String keyword) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getItemById'");
	}

    public List<LibraryItem> getPaginatedItems(String genre, int page, int pageSize) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPaginatedItems'");
    }
}
